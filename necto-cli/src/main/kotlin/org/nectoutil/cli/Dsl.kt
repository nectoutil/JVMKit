package org.nectoutil.cli

@DslMarker
annotation class CliDsl

/**
 * Kotlin DSL entry point.
 *
 * ```kotlin
 * val deploy = command("deploy") {
 *     description("Deploy to environment")
 *     val env by option("--env", default = "staging")
 *     subcommand("production") {
 *         run { deploy(env) }
 *     }
 * }
 * ```
 */
fun command(name: String, block: CommandScope.() -> Unit): Command =
    CommandScope(Command(name)).apply(block).command

@CliDsl
class CommandScope(internal val command: Command) {

    fun description(value: String) {
        command.description = value
    }

    fun option(name: String, description: String = "", default: String = ""): Option =
        Option(name, description, default).also { command.addOption(it) }

    fun subcommand(name: String, block: CommandScope.() -> Unit) {
        command.addSubcommand(CommandScope(Command(name)).apply(block).command)
    }

    fun run(block: () -> Unit) {
        command.assignRunBlock(Runnable { block() })
    }
}
