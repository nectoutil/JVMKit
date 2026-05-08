package org.nectoutil.cli

/**
 * Core command model shared by all language APIs.
 */
class Command @JvmOverloads constructor(
    val name: String,
    var description: String = "",
) {
    private val _subcommands = mutableListOf<Command>()
    private val _options     = mutableListOf<Option>()
    internal var runBlock: Runnable? = null

    val subcommands: List<Command> get() = _subcommands
    val options: List<Option>     get() = _options

    fun addOption(option: Option)        { _options += option }
    fun addSubcommand(command: Command)  { _subcommands += command }
    fun assignRunBlock(block: Runnable)  { runBlock = block }

    fun execute(args: Array<String> = emptyArray()) {
        // TODO: parse args, match subcommands, resolve options
        runBlock?.run()
    }

    companion object {
        @JvmStatic @JvmOverloads
        fun create(name: String, description: String = ""): Command = Command(name, description)
    }
}
