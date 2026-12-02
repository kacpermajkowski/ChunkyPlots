package pl.kacpermajkowski.ChunkyPlots.protections.redstone;

import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.*;
import pl.kacpermajkowski.ChunkyPlots.plot.Plot;
import pl.kacpermajkowski.ChunkyPlots.plot.PlotManager;
import pl.kacpermajkowski.ChunkyPlots.protections.ProtectionUtil;

public class ShriekerProtection implements Listener {
    // TODO: Add a way to disable it in config cuz its prolly a resource hog

    Block lastBlock = null;

    @EventHandler(priority = EventPriority.MONITOR)
    public void bellResonateEvent(BellResonateEvent event) {
        registerBlockEvent(event);
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void bellRingEvent(BellRingEvent event) {
        registerBlockEvent(event);
    }

    //    @EventHandler(priority = EventPriority.MONITOR)
    //    public void BlockBrushEvent(BlockBrushEvent event) {
    //        registerBlockEvent(event);
    //    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void blockBurnEvent(BlockBurnEvent event) {
        registerBlockEvent(event);
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void blockDamageAbortEvent(BlockDamageAbortEvent event) {
        registerBlockEvent(event);
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void blockDamageEvent(BlockDamageEvent event) {
        registerBlockEvent(event);
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void blockDispenseEvent(BlockDispenseEvent event) {
        registerBlockEvent(event);
    }

    //    @EventHandler(priority = EventPriority.MONITOR)
    //    public void BlockDispenseLootEvent(BlockDispenseLootEvent event) {
    //        registerBlockEvent(event);
    //    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void blockDropItemEvent(BlockDropItemEvent event) {
        registerBlockEvent(event);
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void blockExplodeEvent(BlockExplodeEvent event) {
        registerBlockEvent(event);
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void blockFadeEvent(BlockFadeEvent event) {
        registerBlockEvent(event);
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void blockFertilizeEvent(BlockFertilizeEvent event) {
        registerBlockEvent(event);
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void blockIgniteEvent(BlockIgniteEvent event) {
        registerBlockEvent(event);
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void blockPhysicsEvent(BlockPhysicsEvent event) {
        registerBlockEvent(event);
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void blockPistonExtendEvent(org.bukkit.event.block.BlockPistonExtendEvent event) {
        registerBlockEvent(event);
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void blockPistonRetractEvent(org.bukkit.event.block.BlockPistonRetractEvent event) {
        registerBlockEvent(event);
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void blockPlaceEvent(BlockPlaceEvent event) {
        registerBlockEvent(event);
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void blockShearEntityEvent(BlockShearEntityEvent event) {
        registerBlockEvent(event);
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void cauldronLevelChangeEvent(CauldronLevelChangeEvent event) {
        registerBlockEvent(event);
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void fluidLevelChangeEvent(FluidLevelChangeEvent event) {
        registerBlockEvent(event);
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void leavesDecayEvent(LeavesDecayEvent event) {
        registerBlockEvent(event);
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void notePlayEvent(NotePlayEvent event) {
        registerBlockEvent(event);
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void sculkBloomEvent(SculkBloomEvent event) {
        registerBlockEvent(event);
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void spongeAbsorbEvent(SpongeAbsorbEvent event) {
        registerBlockEvent(event);
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void tntPrimeEvent(TNTPrimeEvent event) {
        registerBlockEvent(event);
    }

    public void registerBlockEvent(BlockEvent event) {
        lastBlock = event.getBlock();
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onVibrationSpawn(BlockReceiveGameEvent event) {
        Plot destPlot = PlotManager.getInstance().getPlot(event.getBlock());
        if (destPlot == null) return;

        Entity entity = event.getEntity();
        if (entity instanceof Player player) {
            if (ProtectionUtil.canPlayerAffect(player, destPlot)) return;
        } else if (entity != null) {
            Plot entityPlot = PlotManager.getInstance().getPlot(entity);
            if (entityPlot != null && entityPlot.hasTheSameOwnerAs(destPlot)) return;
        } else if (lastBlock != null) {
            if (ProtectionUtil.canBlockAffect(lastBlock, destPlot)) return;
        }

        event.setCancelled(true);
    }
}
