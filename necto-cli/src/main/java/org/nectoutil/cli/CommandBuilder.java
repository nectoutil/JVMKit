package org.nectoutil.cli;

/**
 * Fluent builder for Java callers.
 *
 * <pre>{@code
 * Command cmd = new CommandBuilder("deploy")
 *     .description("Deploy to environment")
 *     .option(new OptionBuilder("--env").defaultValue("staging").build())
 *     .onRun(() -> System.out.println("deploying"))
 *     .build();
 * }</pre>
 */
public final class CommandBuilder {

    private final String name;
    private String description = "";
    private Runnable runBlock = null;
    private final java.util.List<Option> options = new java.util.ArrayList<>();
    private final java.util.List<Command> subcommands = new java.util.ArrayList<>();

    public CommandBuilder(String name) {
        this.name = name;
    }

    public CommandBuilder description(String description) {
        this.description = description;
        return this;
    }

    public CommandBuilder option(Option option) {
        this.options.add(option);
        return this;
    }

    public CommandBuilder subcommand(Command command) {
        this.subcommands.add(command);
        return this;
    }

    public CommandBuilder onRun(Runnable block) {
        this.runBlock = block;
        return this;
    }

    public Command build() {
        Command cmd = new Command(name, description);
        options.forEach(cmd::addOption);
        subcommands.forEach(cmd::addSubcommand);
        if (runBlock != null) cmd.assignRunBlock(runBlock);
        return cmd;
    }
}
