package system.ext.module.loader;

import com.oplus.module.loader.Module;
import java.util.HashMap;
import java.util.Map;
import system.ext.module.loader.ModuleRegistry;
import system.ext.module.loader.utils.Valid;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class ModuleManager {
    private static final Map<String, ModuleRegistry> sModuleMap = new HashMap();

    private ModuleManager() {
    }

    public ModuleRegistry getRegistry(Module module, ClassLoader loader) {
        String moduleKey = module.mModuleName + module.mJarName;
        if (sModuleMap.containsKey(moduleKey)) {
            return sModuleMap.get(moduleKey);
        }
        ModuleRegistry registry = new ModuleRegistry.Builder().module(module).classloader(loader).create();
        sModuleMap.put(moduleKey, registry);
        return registry;
    }

    public ModuleRegistry getRegistry(Module module) {
        return getRegistry(module, (ClassLoader) null);
    }

    public ModuleRegistry getRegistry(String moduleName, String jarName) {
        return getRegistry(moduleName, jarName, null);
    }

    public ModuleRegistry getRegistry(String moduleName, String jarName, ClassLoader loader) {
        String moduleKey = moduleName + jarName;
        if (sModuleMap.containsKey(moduleKey)) {
            return sModuleMap.get(moduleKey);
        }
        ModuleRegistry registry = new ModuleRegistry.Builder().moduleName(moduleName).jarName(jarName).classloader(loader).create();
        sModuleMap.put(moduleKey, registry);
        return registry;
    }

    public ModuleRegistry getDefaultRegistry() {
        String moduleKey = "defaultdefault";
        if (!sModuleMap.containsKey(moduleKey)) {
            ModuleRegistry registry = new ModuleRegistry.Builder().moduleName("default").jarName("default").registryNames("default").create();
            sModuleMap.put(moduleKey, registry);
            return registry;
        }
        return sModuleMap.get(moduleKey);
    }

    public ModuleRegistry register(String moduleName, String jarName, ClassLoader classLoader, String... registries) {
        String moduleKey = moduleName + jarName;
        if (!Valid.isEmpty(sModuleMap) && sModuleMap.containsKey(moduleKey)) {
            return sModuleMap.get(moduleKey);
        }
        ModuleRegistry.Builder builder = new ModuleRegistry.Builder();
        ModuleRegistry registry = builder.moduleName(moduleName).jarName(jarName).classloader(classLoader).registryNames(registries).create();
        sModuleMap.put(moduleKey, registry);
        return registry;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    private static class Singleton {
        private static final ModuleManager INSTANCE = new ModuleManager();

        private Singleton() {
        }
    }

    public static ModuleManager getInstance() {
        return Singleton.INSTANCE;
    }
}
