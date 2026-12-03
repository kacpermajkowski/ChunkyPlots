package pl.kacpermajkowski.ChunkyPlots.protections.player;

import static pl.kacpermajkowski.ChunkyPlots.protections.ProtectionUtil.getSafeBorderPoint;

import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.util.Vector;
import pl.kacpermajkowski.ChunkyPlots.base.ChunkPos;
import pl.kacpermajkowski.ChunkyPlots.config.lang.Message;
import pl.kacpermajkowski.ChunkyPlots.messages.MessageBuilder;
import pl.kacpermajkowski.ChunkyPlots.plot.Plot;
import pl.kacpermajkowski.ChunkyPlots.plot.PlotManager;

import java.awt.geom.Point2D;

public class PlayerEntryProtection implements Listener {

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onPlayerMove(PlayerMoveEvent event) {
        Player player = event.getPlayer();
        if (event.getTo() == null || event.getFrom().distance(event.getTo()) == 0) return;

        Plot toPlot = PlotManager.getInstance().getPlot(event.getTo());
        if (toPlot == null) return;
        if (!toPlot.isPlayerBlacklisted(player)) return;

        ChunkPos from = ChunkPos.fromLocation(event.getFrom());
        ChunkPos to = ChunkPos.fromLocation(event.getTo());

        if(from.equals(to)){
            Location loc = findClosestPointOutsideChunk(to, event.getTo());
        }





        new MessageBuilder(Message.CANNOT_ENTER_PLOT)
                .username(toPlot.getOwnerName())
                .sendChat(player);
    }

    private Location findClosestPointOutsideChunk(ChunkPos chunk, Location pos) {
        Point2D center = new Point2D.Double(
                chunk.x() * 16 + 8,
                chunk.z() * 16 + 8
        );
        Point2D offset = new Point2D.Double(
                pos.getX() - center.getX(),
                pos.getZ() - center.getY()
        );



    }

}
