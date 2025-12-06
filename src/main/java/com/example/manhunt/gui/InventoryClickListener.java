package com.example.manhunt.gui;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import com.example.manhunt.ManhuntPlugin;
import com.example.manhunt.player.PlayerRole;
import com.example.manhunt.player.PlayerManager;

/**
 * 인벤토리 클릭 이벤트 처리
 */
public class InventoryClickListener implements Listener {
    
    private final ManhuntPlugin plugin;
    
    public InventoryClickListener(ManhuntPlugin plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player)) {
            return;
        }
        
        Player player = (Player) event.getWhoClicked();
        String title = event.getView().getTitle();
        
        // 메뉴 클릭 처리
        if (title.contains("Manhunt 메뉴")) {
            event.setCancelled(true);
            
            ItemStack clicked = event.getCurrentItem();
            if (clicked == null || clicked.getType() == Material.AIR) {
                return;
            }
            
            PlayerManager playerManager = plugin.getPlayerManager();
            
            if (clicked.getType() == Material.RED_WOOL) {
                // 러너 선택
                playerManager.changePlayerRole(player, PlayerRole.RUNNER);
                player.closeInventory();
                player.sendMessage("§a역할이 §c러너§a로 변경되었습니다!");
                
            } else if (clicked.getType() == Material.BLUE_WOOL) {
                // 헌터 선택
                playerManager.changePlayerRole(player, PlayerRole.HUNTER);
                player.closeInventory();
                player.sendMessage("§a역할이 §b헌터§a로 변경되었습니다!");
                
            } else if (clicked.getType() == Material.GRAY_WOOL) {
                // 관전자 선택
                playerManager.changePlayerRole(player, PlayerRole.SPECTATOR);
                player.closeInventory();
                player.sendMessage("§a역할이 §7관전자§a로 변경되었습니다!");
                
            } else if (clicked.getType() == Material.COMPASS) {
                // 게임 상태 표시
                player.sendMessage("§6=== 게임 상태 ===§r");
                player.sendMessage("상태: " + plugin.getGameState().getFormattedName());
                player.sendMessage("플레이어: " + playerManager.getAllPlayers().size());
            }
        }
    }
}
