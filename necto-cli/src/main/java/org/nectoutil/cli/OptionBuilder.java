package org.nectoutil.cli;

/**
 * Fluent builder for {@link Option} — Java callers.
 *
 * <pre>{@code
 * Option env = new OptionBuilder("--env")
 *     .description("Target environment")
 *     .defaultValue("staging")
 *     .build();
 * }</pre>
 */
public final class OptionBuilder {

    private final String name;
    private String description = "";
    private String defaultValue = "";

    public OptionBuilder(String name) {
        this.name = name;
    }

    public OptionBuilder description(String description) {
        this.description = description;
        return this;
    }

    public OptionBuilder defaultValue(String defaultValue) {
        this.defaultValue = defaultValue;
        return this;
    }

    public Option build() {
        return new Option(name, description, defaultValue);
    }
}
