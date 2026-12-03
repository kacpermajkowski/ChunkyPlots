package pl.kacpermajkowski.ChunkyPlots.protections;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockState;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import pl.kacpermajkowski.ChunkyPlots.plot.Plot;
import pl.kacpermajkowski.ChunkyPlots.plot.PlotManager;
import pl.kacpermajkowski.ChunkyPlots.user.UserManager;

public abstract class ProtectionUtil {
    public static boolean canPlayerAffect(Player player, Plot plot) {
        if (player == null) return false;
        if (plot == null) return true;

        if (plot.isPlayerOwner(player) || plot.isPlayerWhitelisted(player)) return true;
        return UserManager.getInstance().getUser(player).isBypassingRestrictions();
    }

    public static boolean canPlayerAffect(Player player, Block block) {
        Plot plot = PlotManager.getInstance().getPlot(block);
        return canPlayerAffect(player, plot);
    }

    public static boolean canPlayerAffect(Player player, BlockState state) {
        Plot plot = PlotManager.getInstance().getPlot(state);
        return canPlayerAffect(player, plot);
    }

    public static boolean canPlayerAffect(Player player, Entity entity) {
        Plot plot = PlotManager.getInstance().getPlot(entity);
        return canPlayerAffect(player, plot);
    }

    public static boolean canPlayerAffectPlots(Player player, List<Plot> plots) {
        if (player == null) return false;
        if (plots == null || plots.isEmpty()) return true;

        for (Plot affectedPlot : plots) {
            if (!canPlayerAffect(player, affectedPlot)) return false;
        }
        return true;
    }

    public static boolean canPlayerAffectBlocks(Player player, List<Block> blocks) {
        if (player == null) return false;
        if (blocks == null || blocks.isEmpty()) return true;

        List<Plot> plots = new ArrayList<>();
        for (Block block : blocks) {
            plots.add(PlotManager.getInstance().getPlot(block));
        }
        return canPlayerAffectPlots(player, plots);
    }

    public static boolean canPlayerAffectEntities(Player player, List<Entity> entities) {
        if (player == null) return false;
        if (entities == null || entities.isEmpty()) return true;

        List<Plot> plots = new ArrayList<>();
        for (Entity entity : entities) {
            plots.add(PlotManager.getInstance().getPlot(entity));
        }
        return canPlayerAffectPlots(player, plots);
    }

    public static boolean canBlockAffect(Block block, Plot affectedPlot) {
        Plot blockPlot = PlotManager.getInstance().getPlot(block);
        return canPlotAffectPlot(blockPlot, affectedPlot);
    }

    public static boolean canBlockAffect(Block block, Block affectedBlock) {
        Plot affectedPlot = PlotManager.getInstance().getPlot(affectedBlock);
        return canBlockAffect(block, affectedPlot);
    }

    public static boolean canBlockAffect(Block block, BlockState affectedBlock) {
        Plot plot = PlotManager.getInstance().getPlot(affectedBlock);
        return canBlockAffect(block, plot);
    }

    public static boolean canBlockAffectEntity(Block block, Entity entity) {
        Plot blockPlot = PlotManager.getInstance().getPlot(block);
        Plot entityPlot = PlotManager.getInstance().getPlot(entity);
        return canPlotAffectPlot(blockPlot, entityPlot);
    }

    public static boolean canEntityAffect(Entity entity, Entity affectedEntity) {
        Plot entityPlot = PlotManager.getInstance().getPlot(entity);
        Plot affectedPlot = PlotManager.getInstance().getPlot(affectedEntity);
        return canPlotAffectPlot(entityPlot, affectedPlot);
    }

    public static boolean canPlotAffectPlot(Plot source, Plot destination) {
        if (destination == null) return true;
        else if (source == null) return false;
        else if (source.hasTheSameOwnerAs(destination)) return true;
        else if (destination.isPlayerWhitelisted(source.getOwnerUUID())) return true;
        else return destination.getOwnerUser().isBypassingRestrictions();
    }

    public static boolean canPlotAffectPlots(Plot plot, List<Plot> plots) {
        if (plots == null || plots.isEmpty()) return true;
        else if (plot == null) return false;

        for (Plot affectedPlot : plots) {
            if (!canPlotAffectPlot(plot, affectedPlot)) return false;
        }
        return true;
    }

}
