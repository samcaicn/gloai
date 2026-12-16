package com.volcengine.zeus;

import android.os.Build;
import androidx.annotation.Keep;
import com.volcengine.zeus.plugin.Plugin;
import com.volcengine.zeus.plugin.PluginManager;
import dalvik.system.BaseDexClassLoader;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Keep
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class PluginClassLoader extends BaseDexClassLoader {
    private static final String TAG = "PluginClassLoader";
    private HashSet<String> allPluginClasses;
    public String[] dependentPackages;
    private final ClassLoader hostClassLoader;
    public List<ClassLoader> otherPluginClassLoader;

    public PluginClassLoader(String str, File file, String str2, List<ClassLoader> list) {
        super(str, file, str2, BaseDexClassLoader.getSystemClassLoader().getParent());
        this.hostClassLoader = PluginClassLoader.class.getClassLoader();
        this.otherPluginClassLoader = list;
    }

    private ClassNotFoundException handleException(StringBuilder sb, ClassNotFoundException classNotFoundException, ClassNotFoundException classNotFoundException2) {
        if (classNotFoundException == null) {
            return classNotFoundException2;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            classNotFoundException.addSuppressed(classNotFoundException2);
            return classNotFoundException;
        }
        sb.append(classNotFoundException2.getCause());
        sb.append("\n");
        return new ClassNotFoundException(sb.toString(), classNotFoundException2);
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public Class<?> findClass(String str) {
        List<ClassLoader> list;
        HashSet<String> hashSet = this.allPluginClasses;
        Class<?> cls = null;
        if (hashSet == null || hashSet.contains(str)) {
            try {
                cls = super.findClass(str);
                e = null;
            } catch (ClassNotFoundException e) {
                e = e;
            }
        } else {
            e = null;
        }
        StringBuilder sb = new StringBuilder("loadClass from :\n");
        if (cls == null && (list = this.otherPluginClassLoader) != null) {
            Iterator<ClassLoader> it = list.iterator();
            while (it.hasNext()) {
                try {
                    cls = it.next().loadClass(str);
                } catch (ClassNotFoundException e2) {
                    e = handleException(sb, e, e2);
                }
            }
        }
        if (cls == null) {
            parseDependentPlugins();
            List<ClassLoader> list2 = this.otherPluginClassLoader;
            if (list2 != null) {
                Iterator<ClassLoader> it2 = list2.iterator();
                while (it2.hasNext()) {
                    try {
                        cls = it2.next().loadClass(str);
                    } catch (ClassNotFoundException e3) {
                        e = handleException(sb, e, e3);
                    }
                }
            }
        }
        if (cls == null) {
            try {
                cls = this.hostClassLoader.loadClass(str);
            } catch (ClassNotFoundException e4) {
                e = handleException(sb, e, e4);
            }
        }
        if (cls != null) {
            return cls;
        }
        if (e == null) {
            throw new ClassNotFoundException(str + " class not found in PluginClassLoader");
        }
        throw e;
    }

    public void parseDependentPlugins() {
        String[] strArr = this.dependentPackages;
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        for (String str : strArr) {
            Plugin plugin = PluginManager.getInstance().getPlugin(str);
            if (plugin != null && plugin.mClassLoader != null) {
                if (this.otherPluginClassLoader == null) {
                    this.otherPluginClassLoader = new CopyOnWriteArrayList();
                }
                this.otherPluginClassLoader.add(plugin.mClassLoader);
            }
        }
    }

    public void setAllPluginClasses(HashSet<String> hashSet) {
        this.allPluginClasses = hashSet;
    }
}
