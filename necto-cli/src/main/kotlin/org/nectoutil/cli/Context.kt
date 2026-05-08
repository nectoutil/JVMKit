package org.nectoutil.cli

class Context private constructor(
    val parent: Context?,

    val allowInterspersedArgs: Boolean,

    val allowGroupedShortOptions: Boolean,

    val autoEnvvarPrefix: String?,

    val printExtraMessages: Boolean,

    val helpOptionNames: Set<String>,

    val helpFormatter: (Context) -> HelpFormatter,

    val transformToken: Context.(String) -> String,

    var readArgumentFile: ((filename: String) -> String)?,

    val readEnvvarBeforeValueSource: Boolean,

    val valueSource: ValueSource?,

    val suggestTypoCorrection: TypoSuggestor,

    val localization: Localization,

    val readEnvvar: (String) -> String?,

    val data: MutableMap<String, Any?>,

    val echoMessage: MessageEchoer,

    val exitProcess: (status: Int) -> Unit,
) {
    var invokedSubcommands: List<BaseCliCommand<*>> = emptyList()
        internal set

    var errorEncountered: Boolean = false
        internal set

    class Builder(command) {

    }

    companion object {
        internal fun build(

        ): Context {
            with(Builder(command, parent)) {
                
            }
        }
    }
}