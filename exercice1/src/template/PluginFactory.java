package template;

public class PluginFactory {
    public Plugin createPlugin() {
        return new PluginImpl();
    }
}
