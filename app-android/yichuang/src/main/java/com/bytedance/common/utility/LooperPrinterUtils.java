package com.bytedance.common.utility;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.Printer;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LooperPrinterUtils {
    private static final int DEFAULT_MAX_COUNT = 5;
    private static boolean isInit = false;
    private static int mMaxCount = 5;
    private static PrinterListener sListener;
    private static Printer sOriginPrinter;
    private static PrinterWrapper sPrinterWrapper;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface PrinterListener {
        void onDuration(long j);
    }

    private LooperPrinterUtils() {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class PrinterWrapper implements Printer {
        private static final char END = '<';
        private static final char START = '>';
        List<Printer> mPrinters = new ArrayList();
        List<Printer> mRemovePrinters = new ArrayList();
        List<Printer> mAddPrinters = new ArrayList();
        boolean haveRemove = false;
        boolean haveAdd = false;

        PrinterWrapper() {
        }

        @Override // android.util.Printer
        public void println(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            long currentTimeMillis = LooperPrinterUtils.sListener != null ? System.currentTimeMillis() : 0L;
            if (str.charAt(0) == '>' && this.haveAdd) {
                Iterator<Printer> it = this.mAddPrinters.iterator();
                while (it.hasNext()) {
                    Printer printer = (Printer) ZeusTransformUtils.preCheckCast(it.next(), Printer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (!this.mPrinters.contains(printer)) {
                        this.mPrinters.add(printer);
                    }
                }
                this.mAddPrinters.clear();
                this.haveAdd = false;
            }
            if (this.mPrinters.size() > LooperPrinterUtils.mMaxCount) {
                Log.e("LooperPrinterUtils", "wrapper contains too many printer,please check if the useless printer have been removed");
            }
            Iterator<Printer> it2 = this.mPrinters.iterator();
            while (it2.hasNext()) {
                Printer printer2 = (Printer) ZeusTransformUtils.preCheckCast(it2.next(), Printer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (printer2 != null) {
                    printer2.println(str);
                }
            }
            if (str.charAt(0) == '<' && this.haveRemove) {
                Iterator<Printer> it3 = this.mRemovePrinters.iterator();
                while (it3.hasNext()) {
                    Printer printer3 = (Printer) ZeusTransformUtils.preCheckCast(it3.next(), Printer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.mPrinters.remove(printer3);
                    this.mAddPrinters.remove(printer3);
                }
                this.mRemovePrinters.clear();
                this.haveRemove = false;
            }
            if (LooperPrinterUtils.sListener == null || currentTimeMillis <= 0) {
                return;
            }
            LooperPrinterUtils.sListener.onDuration(System.currentTimeMillis() - currentTimeMillis);
        }
    }

    public static void init() {
        if (isInit) {
            return;
        }
        isInit = true;
        sPrinterWrapper = new PrinterWrapper();
        Printer currentPrinter = getCurrentPrinter();
        sOriginPrinter = currentPrinter;
        if (currentPrinter != null) {
            sPrinterWrapper.mPrinters.add(sOriginPrinter);
        }
        Looper.getMainLooper().setMessageLogging(sPrinterWrapper);
    }

    public static void release() {
        if (isInit) {
            isInit = false;
            Looper.getMainLooper().setMessageLogging(sOriginPrinter);
            sPrinterWrapper = null;
        }
    }

    public static void addMessageLogging(Printer printer) {
        Printer printer2 = (Printer) ZeusTransformUtils.wrapperContextForParams(printer, Printer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (printer2 == null || sPrinterWrapper.mAddPrinters.contains(printer2)) {
            return;
        }
        sPrinterWrapper.mAddPrinters.add(printer2);
        sPrinterWrapper.haveAdd = true;
    }

    public static void removeMessageLogging(Printer printer) {
        Printer printer2 = (Printer) ZeusTransformUtils.wrapperContextForParams(printer, Printer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (printer2 == null || sPrinterWrapper.mRemovePrinters.contains(printer2)) {
            return;
        }
        sPrinterWrapper.mRemovePrinters.add(printer2);
        sPrinterWrapper.haveRemove = true;
    }

    private static Printer getCurrentPrinter() {
        try {
            Field declaredField = ZeusTransformUtils.forName("android.os.Looper", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDeclaredField("mLogging");
            declaredField.setAccessible(true);
            return (Printer) ZeusTransformUtils.preCheckCast(declaredField.get(Looper.getMainLooper()), Printer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Exception unused) {
            return null;
        }
    }

    public static void setMaxCount(int i) {
        mMaxCount = i;
    }

    public static List<Printer> getPrinters() {
        PrinterWrapper printerWrapper = sPrinterWrapper;
        if (printerWrapper != null) {
            return printerWrapper.mPrinters;
        }
        return null;
    }

    public static void setPrinterLisnter(PrinterListener printerListener) {
        sListener = (PrinterListener) ZeusTransformUtils.wrapperContextForParams(printerListener, PrinterListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
