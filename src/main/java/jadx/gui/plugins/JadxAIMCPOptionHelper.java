package jadx.gui.plugins;

import jadx.api.plugins.options.OptionFlag;
import jadx.api.plugins.options.impl.BasePluginOptionsBuilder;

import static jadx.gui.plugins.JadxAIMCP.PLUGIN_ID;

public class JadxAIMCPOptionHelper extends BasePluginOptionsBuilder {
    private String port;

    @Override
    public void registerOptions() {
        strOption(PLUGIN_ID + ".port")
            .description("Port number on which the jadx mcp plugin will listen on")
            .defaultValue("8650")
            .flags(OptionFlag.PER_PROJECT)
            .setter(v -> port = v);
    }

    public String getPort() {
        return port;
    }
}
