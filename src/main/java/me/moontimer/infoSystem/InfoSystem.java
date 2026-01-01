package me.moontimer.infoSystem;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.PluginCommand;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class InfoSystem extends JavaPlugin implements Listener, CommandExecutor {

    private static final LegacyComponentSerializer AMP = LegacyComponentSerializer.legacyAmpersand();

    @Override
    public void onEnable() {
        registerCommand("tutorial");
        registerCommand("ranginfo");
        registerCommand("ranginfohero");
        registerCommand("regeln");
        getServer().getPluginManager().registerEvents(this, this);
    }

    @Override
    public void onDisable() {
        // No shutdown logic needed.
    }

    private void registerCommand(String name) {
        PluginCommand command = getCommand(name);
        assert command != null;
        command.setExecutor(this);
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Nur Spieler können diesen Befehl benutzen.");
            return true;
        }

        String name = command.getName().toLowerCase(Locale.ROOT);
        switch (name) {
            case "tutorial" -> openTutorial(player);
            case "ranginfo" -> openRanginfo(player);
            case "ranginfohero" -> openRanginfoHero(player);
            case "regeln" -> openRegeln(player);
            default -> {
                return false;
            }
        }
        return true;
    }

    private void openTutorial(Player player) {
        Inventory inv = createMenu(MenuType.TUTORIAL, 36, "&6Tutorial");
        fillWithFiller(inv);

        inv.setItem(10, item(Material.ENDER_PEARL, "&e1. &6/rtp", "&7Zufälliger Teleport"));
        inv.setItem(11, item(Material.GRASS_BLOCK, "&e2. &6/c &7oder &6/claim", "&7Grundstück claimen"));
        inv.setItem(12, item(Material.RED_BED, "&e3. &6/sethome", "&7Home setzen"));
        inv.setItem(13, item(Material.ENDER_EYE, "&e4. &6/home", "&7Zum Home teleportieren"));
        inv.setItem(14, item(Material.NETHER_STAR, "&e5. &6/perks", "&7Alle Perks ansehen"));
        inv.setItem(15, item(Material.EMERALD, "&e6. &6/perks buy <Perk>", "&7Perk kaufen"));
        inv.setItem(16, item(Material.PAPER, "&e7. &6/mail NoahAman", "&7Support kontaktieren"));
        inv.setItem(19, item(Material.BOOK, "&e8. &6/ranginfo", "&7Infos zu den Rängen"));
        inv.setItem(20, item(Material.COMPASS, "&e9. &6/spawn", "&7Zum Spawn gelangen"));
        inv.setItem(21, item(Material.BOOKSHELF, "&e10. &6/regeln", "&7Regeln ansehen"));
        inv.setItem(22, item(Material.CHEST, "&e11. &6/shop", "&7Items kaufen/verkaufen"));
        inv.setItem(23, item(Material.HOPPER, "&e12. &6/sellgui", "&7Items einfacher verkaufen"));
        inv.setItem(24, item(Material.EMERALD_BLOCK, "&e13. &6/ah", "&7Items von Spielern kaufen"));
        inv.setItem(25, item(Material.GOLD_BLOCK, "&e14. &6/ah sell", "&7Items an Spieler verkaufen"));
        inv.setItem(35, item(Material.BARRIER, "&eRegeln", "&7Komme hier zu den Regeln"));


        player.openInventory(inv);
    }

    private void openRanginfo(Player player) {
        Inventory inv = createMenu(MenuType.RANGINFO, 27, "&6Ranginfo");
        fillWithFiller(inv);

        ItemStack hero = item(
                Material.NETHERITE_CHESTPLATE,
                "&c&lHERO",
                "&7Exklusiver Rang",
                "&eKlicke für Details"
        );
        inv.setItem(13, hero);

        player.openInventory(inv);
    }

    private void openRanginfoHero(Player player) {
        Inventory inv = createMenu(MenuType.HERO_INFO, 54, "&c&lHERO RANG");
        fillWithFiller(inv);

        inv.setItem(4, item(Material.NETHERITE_CHESTPLATE, "&c&lHERO RANG", "&7Exklusiver Rang"));
        inv.setItem(13, item(Material.PAPER, "&cVorteile"));
        inv.setItem(31, item(Material.BOOK, "&cPerks"));

        inv.setItem(11, item(Material.GOLD_INGOT, "&7Preis", "&eKann aus Kiste gezogen werden!"));
        inv.setItem(15, item(Material.NAME_TAG, "&eHero Prefix", "&7(&c&l!HERO!&7)"));
        inv.setItem(20, item(Material.FEATHER, "&e/fly", "&7Fliegen im gesamten Server"));
        inv.setItem(22, item(Material.CHEST, "&e/gkits hero", "&7Exklusives Hero-Kit"));
        inv.setItem(24, item(
                Material.MAP,
                "&e200 Chunks",
                "&7Es können mit /claim 200",
                "&7Chunks mehr geclaimt werden!"
        ));

        inv.setItem(38, item(Material.BAT_SPAWN_EGG, "&eBat Perk"));
        inv.setItem(40, item(Material.PARROT_SPAWN_EGG, "&eBird Perk"));
        inv.setItem(42, item(Material.CHICKEN_SPAWN_EGG, "&eChicken Perk"));
        inv.setItem(46, item(Material.BLAZE_POWDER, "&eFire Resistance Perk"));
        inv.setItem(48, item(Material.SLIME_BLOCK, "&eHulk Perk"));
        inv.setItem(50, item(Material.TRIDENT, "&ePoseidon Perk"));
        inv.setItem(52, item(Material.SUGAR, "&eSpeed Perk"));

        player.openInventory(inv);
    }

    private void openRegeln(Player player) {
        Inventory inv = createMenu(MenuType.REGELN, 54, "&6Serverregeln");
        fillWithFiller(inv);

        inv.setItem(4, item(Material.LECTERN, "&6Serverregeln", "&7Bitte halte dich daran"));

        inv.setItem(10, item(Material.PAPER, "&eRegel 1", "&7Kein Spam, Caps oder Chat-Flood."));
        inv.setItem(12, item(Material.PAPER, "&eRegel 2", "&7Beleidigungen, Rassismus", "&7und Diskriminierung sind verboten."));
        inv.setItem(14, item(Material.PAPER, "&eRegel 3", "&7Respektvoller Umgang mit", "&7allen Spielern und Teammitgliedern."));
        inv.setItem(16, item(Material.PAPER, "&eRegel 4", "&7Kein Cheaten, Hacken", "&7oder Bugusing."));
        inv.setItem(19, item(Material.PAPER, "&eRegel 5", "&7AFK-Farmen nur,", "&7wenn erlaubt."));
        inv.setItem(21, item(Material.PAPER, "&eRegel 6", "&7Kein Griefing oder Stehlen", "&7in Claims."));
        inv.setItem(23, item(Material.PAPER, "&eRegel 7", "&7PvP nur mit Zustimmung", "&7beider Spieler."));
        inv.setItem(25, item(Material.PAPER, "&eRegel 8", "&7Keine Werbung für andere", "&7Server oder Discords."));
        inv.setItem(28, item(Material.PAPER, "&eRegel 9", "&7Unangemessene Skins", "&7und Namen sind verboten."));
        inv.setItem(30, item(Material.PAPER, "&eRegel 10", "&7Das Umgehen von Strafen", "&7ist verboten."));
        inv.setItem(32, item(Material.PAPER, "&eRegel 11", "&7Anweisungen des Server-Teams", "&7sind zu befolgen."));
        inv.setItem(34, item(Material.PAPER, "&eRegel 12", "&7Unwissenheit schützt nicht", "&7vor Strafe."));

        inv.setItem(49, item(
                Material.REDSTONE_BLOCK,
                "&cStrafen",
                "&7Bei Regelverstoss drohen",
                "&eMute, Kick, Ban &coder &eWarnungen."
        ));

        player.openInventory(inv);
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        Inventory top = event.getView().getTopInventory();
        if (!(top.getHolder() instanceof GuiHolder holder)) {
            return;
        }

        event.setCancelled(true);

        if (!top.equals(event.getClickedInventory())) {
            return;
        }

        if (!(event.getWhoClicked() instanceof Player player)) {
            return;
        }

        if (holder.type == MenuType.RANGINFO && event.getSlot() == 13) {
            openRanginfoHero(player);
        } else if (holder.type == MenuType.TUTORIAL && event.getSlot() == 35) {
            openRegeln(player);
        }
    }

    @EventHandler
    public void onInventoryDrag(InventoryDragEvent event) {
        Inventory top = event.getView().getTopInventory();
        if (top.getHolder() instanceof GuiHolder) {
            event.setCancelled(true);
        }
    }

    private Inventory createMenu(MenuType type, int size, String title) {
        GuiHolder holder = new GuiHolder(type);
        Inventory inv = Bukkit.createInventory(holder, size, c(title));
        holder.inventory = inv;
        return inv;
    }

    private void fillWithFiller(Inventory inv) {
        ItemStack filler = fillerItem();
        for (int i = 0; i < inv.getSize(); i++) {
            inv.setItem(i, filler.clone());
        }
    }

    private ItemStack fillerItem() {
        ItemStack stack = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);
        ItemMeta meta = stack.getItemMeta();
        meta.displayName(c("&7 "));
        stack.setItemMeta(meta);
        return stack;
    }

    private ItemStack item(Material material, String name, String... lore) {
        ItemStack stack = new ItemStack(material);
        ItemMeta meta = stack.getItemMeta();
        meta.displayName(c(name));
        if (lore != null && lore.length > 0) {
            List<Component> lines = new ArrayList<>(lore.length);
            for (String line : lore) {
                lines.add(c(line));
            }
            meta.lore(lines);
        }
        meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_ENCHANTS);
        stack.setItemMeta(meta);
        return stack;
    }

    private static Component c(String message) {
        return AMP.deserialize(message);
    }

    private enum MenuType {
        TUTORIAL,
        RANGINFO,
        HERO_INFO,
        REGELN
    }

    private static final class GuiHolder implements InventoryHolder {
        private final MenuType type;
        private Inventory inventory;

        private GuiHolder(MenuType type) {
            this.type = type;
        }

        @Override
        public Inventory getInventory() {
            return inventory;
        }
    }
}
