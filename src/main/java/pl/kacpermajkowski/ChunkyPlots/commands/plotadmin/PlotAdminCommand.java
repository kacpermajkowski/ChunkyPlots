package pl.kacpermajkowski.ChunkyPlots.commands.plotadmin;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.bukkit.command.CommandSender;
import pl.kacpermajkowski.ChunkyPlots.commands.Command;
import pl.kacpermajkowski.ChunkyPlots.commands.Subcommand;
import pl.kacpermajkowski.ChunkyPlots.commands.plotadmin.subcommands.block.PlotAdminBlockCommand;
import pl.kacpermajkowski.ChunkyPlots.commands.plotadmin.subcommands.bypass.PlotAdminBypassCommand;
import pl.kacpermajkowski.ChunkyPlots.commands.plotadmin.subcommands.help.PlotAdminHelpCommand;

public class PlotAdminCommand extends Command {
    private static PlotAdminCommand instance;
    private final List<Subcommand> subcommands;

    private PlotAdminCommand() {
        subcommands = new ArrayList<>();
        subcommands.add(new PlotAdminHelpCommand());
        subcommands.add(new PlotAdminBlockCommand());
        subcommands.add(new PlotAdminBypassCommand());
    }

    protected List<Subcommand> getSubcommands() {
        return Collections.unmodifiableList(subcommands);
    }

    @Override
    public void execute(CommandSender sender, String[] args) {
        getSubcommand("help").execute(sender, args);
    }

    public static PlotAdminCommand getInstance() {
        if (instance == null) {
            instance = new PlotAdminCommand();
        }
        return instance;
    }
}
