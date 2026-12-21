package fr.texturestudio;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.util.InputUtil;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;

public final class TextureStudioClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        var key = KeyBindingHelper.registerKeyBinding(new net.minecraft.client.option.KeyBinding(
                "key.texturestudio.open", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT,
                net.minecraft.client.option.KeyBinding.Category.create(Identifier.of("texturestudio", "main"))));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (key.wasPressed()) client.setScreen(new TextureStudioScreen());
        });
    }

    private static final class TextureStudioScreen extends Screen {
        private final List<Entry> entries = List.of(
                new Entry("Épées", "Diamant", Items.DIAMOND_SWORD),
                new Entry("Épées", "Netherite", Items.NETHERITE_SWORD),
                new Entry("Haches", "Diamant", Items.DIAMOND_AXE),
                new Entry("Arcs", "Arc", Items.BOW),
                new Entry("Minerais", "Diamant", Items.DIAMOND_ORE),
                new Entry("Minerais", "Émeraude", Items.EMERALD_ORE),
                new Entry("Blocs", "Pierre", Items.STONE),
                new Entry("Armures", "Casque en diamant", Items.DIAMOND_HELMET),
                new Entry("Objets", "Pomme dorée", Items.GOLDEN_APPLE),
                new Entry("Objets", "Totem", Items.TOTEM_OF_UNDYING),
                new Entry("Objets", "Perle de l'Ender", Items.ENDER_PEARL)
        );
        private String category = "Tout";
        private String selected = "Épées:Diamant";
        private TextFieldWidget search;
        private final List<ButtonWidget> resultButtons = new ArrayList<>();
        private int page = 0;

        protected TextureStudioScreen() { super(Text.literal("Texture Studio")); }

        @Override
        protected void init() {
            int left = width / 2 - 150;
            search = new TextFieldWidget(textRenderer, left, 34, 300, 20, Text.literal("Rechercher"));
            search.setPlaceholder(Text.literal("Rechercher un objet..."));
            search.setChangedListener(value -> refreshResults());
            addDrawableChild(search);
            String[] cats = {"Tout", "Épées", "Haches", "Arcs", "Minerais", "Blocs", "Armures", "Objets"};
            int x = left;
            for (String cat : cats) {
                int w = cat.equals("Tout") ? 38 : 54;
                addDrawableChild(ButtonWidget.builder(Text.literal(cat), b -> { category = cat; refreshResults(); })
                        .dimensions(x, 62, w, 20).build());
                x += w + 3;
                if (x > left + 300) break;
            }
            addDrawableChild(ButtonWidget.builder(Text.literal("Fermer"), b -> close())
                    .dimensions(left + 235, height - 32, 65, 20).build());
            refreshResults();
        }

        private void refreshResults() {
            for (ButtonWidget button : resultButtons) remove(button);
            resultButtons.clear();
            String q = search == null ? "" : search.getText().toLowerCase();
            int row = 0;
            for (Entry entry : entries) {
                if (!category.equals("Tout") && !entry.category.equals(category)) continue;
                if (!entry.name.toLowerCase().contains(q) && !entry.category.toLowerCase().contains(q)) continue;
                if (row >= 9) break;
                String id = entry.category + ":" + entry.name;
                ButtonWidget button = ButtonWidget.builder(Text.literal((selected.equals(id) ? "▶ " : "") + entry.name), b -> {
                    selected = id;
                    refreshResults();
                }).dimensions(width / 2 - 145, 94 + row * 25, 290, 21).build();
                resultButtons.add(button);
                addDrawableChild(button);
                row++;
            }
        }

        @Override
        public void render(net.minecraft.client.gui.DrawContext context, int mouseX, int mouseY, float delta) {
            super.render(context, mouseX, mouseY, delta);
            context.drawCenteredTextWithShadow(textRenderer, title, width / 2, 12, 0xFFFFFFFF);
            context.drawCenteredTextWithShadow(textRenderer, "Pack actif : textures de base Minecraft", width / 2, height - 52, 0xFFA0FFA0);
            context.drawCenteredTextWithShadow(textRenderer, "Sélection : " + selected.replace(':', ' '), width / 2, height - 68, 0xFFFFFFFF);
        }

        private record Entry(String category, String name, Item item) {}
    }
}
