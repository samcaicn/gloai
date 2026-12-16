package com.mediatek.cpuloading;

import android.os.StrictMode;
import android.os.UEventObserver;
import android.util.Slog;
import com.mediatek.boostfwk.utils.Config;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringWriter;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public class CpuLoadingObserver {
    private static final String BACKGROUND_CPUS_PATH = "/dev/cpuset/background/cpus";
    private static final String CORE_CPUS = "/proc/cpu_loading/core_cpus";
    private static final String CORE_CPUS_THRESHOLD = "/proc/cpu_loading/core_cpus_overThrhld";
    private static final String CPUS_PATH = "/dev/cpuset/cpus";
    private static final String CPU_POLICY_PATH_PREFIX = "sys/devices/system/cpu/cpufreq/policy";
    private static final String OVER_THRESHOLD = "/proc/cpu_loading/overThrhld";
    private static final String POLLING_ON_OFF = "/proc/cpu_loading/onoff";
    private static final String POLLING_TIME_SECOND = "/proc/cpu_loading/poltime_secs";
    private static final String RELATED_CPUS = "/related_cpus";
    private static final String SPECIFY_32BIT_CPUS_PATH = "sys/devices/system/cpu/aarch32_el0";
    private static final String SPECIFY_CPUS = "/proc/cpu_loading/specify_cpus";
    private static final String SPECIFY_OVER_THRESHOLD = "/proc/cpu_loading/specify_overThrhld";
    private static final String UEVENT_PATH = "DEVPATH=/devices/virtual/misc/cpu_loading";
    private String mCoreCpus;
    private Observer mObserver;
    private String mSpecifyCpus;
    private static final String TAG = CpuLoadingObserver.class.getSimpleName();
    private static int DEFAULT_THRESHOLD = 85;
    private static int DEFAULT_WINDOW = 10;
    private static int DEFAULT_SPECIFY_THRESHOLD = 85;
    private static int SPECIFY_RELEASE_TARGET = 15;
    private static int MAX_CORE_COUNT = 16;
    private int mThreshold = DEFAULT_THRESHOLD;
    private int mWindow = DEFAULT_WINDOW;
    private int mSpecifyThreshold = DEFAULT_SPECIFY_THRESHOLD;
    private MyUEventObserver mUEventObserver = new MyUEventObserver();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    public interface Observer {
        void onHighCpuLoading(int i);
    }

    public CpuLoadingObserver() {
        this.mSpecifyCpus = "";
        this.mCoreCpus = "";
        this.mSpecifyCpus = readSpecifyCpus();
        this.mCoreCpus = readCoreCpus();
    }

    public void setObserver(Observer observer) {
        this.mObserver = observer;
    }

    public void startObserving() {
        writeFile(POLLING_ON_OFF, Config.USER_CONFIG_DEFAULT_TYPE);
        writeFile(OVER_THRESHOLD, String.valueOf(this.mThreshold));
        writeFile(POLLING_TIME_SECOND, String.valueOf(this.mWindow));
        if (!this.mSpecifyCpus.equals("")) {
            writeFile(SPECIFY_CPUS, this.mSpecifyCpus);
            writeFile(SPECIFY_OVER_THRESHOLD, String.valueOf(this.mSpecifyThreshold));
        }
        if (!this.mCoreCpus.equals(this.mSpecifyCpus) && !this.mCoreCpus.equals("")) {
            writeFile(CORE_CPUS, this.mCoreCpus);
            writeFile(CORE_CPUS_THRESHOLD, String.valueOf(DEFAULT_SPECIFY_THRESHOLD));
        }
        this.mUEventObserver.startObserving(UEVENT_PATH);
    }

    private String readSpecifyCpus() {
        String specifyCpus = readFile(SPECIFY_32BIT_CPUS_PATH);
        if (specifyCpus.equals("")) {
            specifyCpus = readFile(BACKGROUND_CPUS_PATH);
        }
        if (specifyCpus.equals("")) {
            return "";
        }
        String[] arr = specifyCpus.split("-");
        if (arr.length == 2) {
            return arr[1].trim() + arr[0].trim();
        }
        return specifyCpus;
    }

    private String readCoreCpus() {
        String coreCpus = "";
        int cpuCount = 0;
        String cpusValue = readFile(CPUS_PATH);
        if (!cpusValue.equals("")) {
            String[] arr = cpusValue.split("-");
            if (arr.length == 2) {
                cpuCount = Integer.valueOf(arr[1].trim()).intValue();
            }
        }
        int startCpuNumber = 0;
        int endCpuNumber = 0;
        int i = 0;
        while (i < MAX_CORE_COUNT && startCpuNumber < cpuCount) {
            String coreXCpus = readFile(CPU_POLICY_PATH_PREFIX + i + RELATED_CPUS);
            if (!coreXCpus.equals("")) {
                String[] arr2 = coreXCpus.split(" ");
                if (arr2.length > 0) {
                    endCpuNumber = Integer.valueOf(arr2[arr2.length - 1].trim()).intValue();
                }
                if (i > 0 && (endCpuNumber >= cpuCount || endCpuNumber == startCpuNumber)) {
                    break;
                }
                coreCpus = "" + endCpuNumber + startCpuNumber + coreCpus;
                startCpuNumber = endCpuNumber + 1;
                i = endCpuNumber;
            }
            i++;
        }
        return coreCpus;
    }

    public void stopObserving() {
        writeFile(POLLING_ON_OFF, "0");
        this.mUEventObserver.stopObserving();
        this.mObserver = null;
    }

    private void writeFile(String filePath, String value) {
        if (filePath == null) {
            return;
        }
        File file = new File(filePath);
        if (!file.exists()) {
            Slog.w(TAG, "file is not exist, path:" + filePath);
            return;
        }
        FileOutputStream out = null;
        StrictMode.ThreadPolicy oldPolicy = StrictMode.allowThreadDiskReads();
        StrictMode.allowThreadDiskWrites();
        try {
            try {
                out = new FileOutputStream(file);
                out.write(value.getBytes());
                out.flush();
            } catch (IOException e) {
                e.printStackTrace();
                if (out != null) {
                    try {
                        out.close();
                    } catch (IOException e2) {
                        ioe = e2;
                        ioe.printStackTrace();
                        StrictMode.setThreadPolicy(oldPolicy);
                    }
                }
            }
            try {
                out.close();
            } catch (IOException e3) {
                ioe = e3;
                ioe.printStackTrace();
                StrictMode.setThreadPolicy(oldPolicy);
            }
            StrictMode.setThreadPolicy(oldPolicy);
        } catch (Throwable th) {
            if (out != null) {
                try {
                    out.close();
                } catch (IOException ioe) {
                    ioe.printStackTrace();
                }
            }
            StrictMode.setThreadPolicy(oldPolicy);
            throw th;
        }
    }

    private String readFile(String filePath) {
        if (filePath == null) {
            return "";
        }
        File file = new File(filePath);
        if (!file.exists()) {
            Slog.w(TAG, "file is not exist, path:" + filePath);
            return "";
        }
        FileInputStream in = null;
        try {
            try {
                in = new FileInputStream(file);
                InputStreamReader input = new InputStreamReader(in, "UTF-8");
                StringWriter output = new StringWriter();
                char[] buffer = new char[1024];
                long count = 0;
                while (true) {
                    int n = input.read(buffer);
                    if (-1 == n) {
                        break;
                    }
                    output.write(buffer, 0, n);
                    count += n;
                }
                String obj = output.toString();
                try {
                    in.close();
                } catch (IOException ioe) {
                    ioe.printStackTrace();
                }
                return obj;
            } catch (Throwable th) {
                if (in != null) {
                    try {
                        in.close();
                    } catch (IOException ioe2) {
                        ioe2.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException e) {
            e.printStackTrace();
            if (in != null) {
                try {
                    in.close();
                } catch (IOException ioe3) {
                    ioe3.printStackTrace();
                }
            }
            return "";
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    private class MyUEventObserver extends UEventObserver {
        private MyUEventObserver() {
        }

        public void onUEvent(UEventObserver.UEvent event) {
            String over = event.get("over");
            String specify_over = event.get("specify_over");
            String cpu_cores_over = event.get("cpu_cores_over");
            if (over != null && over.equals(Config.USER_CONFIG_DEFAULT_TYPE)) {
                CpuLoadingObserver.this.mObserver.onHighCpuLoading(-1);
                return;
            }
            if (specify_over != null && specify_over.equals(Config.USER_CONFIG_DEFAULT_TYPE)) {
                CpuLoadingObserver.this.mObserver.onHighCpuLoading(CpuLoadingObserver.SPECIFY_RELEASE_TARGET);
            } else if (cpu_cores_over != null && cpu_cores_over.equals(Config.USER_CONFIG_DEFAULT_TYPE)) {
                CpuLoadingObserver.this.mObserver.onHighCpuLoading(CpuLoadingObserver.SPECIFY_RELEASE_TARGET);
            }
        }
    }
}
