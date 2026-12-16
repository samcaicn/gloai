package sun.net;

import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ProgressMonitor {
    private static ProgressMeteringPolicy meteringPolicy = new DefaultProgressMeteringPolicy();
    private static ProgressMonitor pm = new ProgressMonitor();
    private ArrayList<ProgressSource> progressSourceList = new ArrayList<>();
    private ArrayList<ProgressListener> progressListenerList = new ArrayList<>();

    public static synchronized ProgressMonitor getDefault() {
        ProgressMonitor progressMonitor;
        synchronized (ProgressMonitor.class) {
            progressMonitor = pm;
        }
        return progressMonitor;
    }

    public static synchronized void setDefault(ProgressMonitor m) {
        synchronized (ProgressMonitor.class) {
            if (m != null) {
                pm = m;
            }
        }
    }

    public static synchronized void setMeteringPolicy(ProgressMeteringPolicy policy) {
        synchronized (ProgressMonitor.class) {
            if (policy != null) {
                meteringPolicy = policy;
            }
        }
    }

    public ArrayList<ProgressSource> getProgressSources() {
        ArrayList<ProgressSource> snapshot = new ArrayList<>();
        try {
            synchronized (this.progressSourceList) {
                Iterator<ProgressSource> iter = this.progressSourceList.iterator();
                while (iter.hasNext()) {
                    ProgressSource pi = iter.next();
                    snapshot.add((ProgressSource) pi.clone());
                }
            }
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
        return snapshot;
    }

    public synchronized int getProgressUpdateThreshold() {
        return meteringPolicy.getProgressUpdateThreshold();
    }

    public boolean shouldMeterInput(URL url, String method) {
        return meteringPolicy.shouldMeterInput(url, method);
    }

    public void registerSource(ProgressSource pi) {
        synchronized (this.progressSourceList) {
            if (this.progressSourceList.contains(pi)) {
                return;
            }
            this.progressSourceList.add(pi);
            if (this.progressListenerList.size() > 0) {
                ArrayList<ProgressListener> listeners = new ArrayList<>();
                synchronized (this.progressListenerList) {
                    Iterator<ProgressListener> iter = this.progressListenerList.iterator();
                    while (iter.hasNext()) {
                        listeners.add(iter.next());
                    }
                }
                Iterator<ProgressListener> iter2 = listeners.iterator();
                while (iter2.hasNext()) {
                    ProgressListener pl = iter2.next();
                    ProgressEvent pe = new ProgressEvent(pi, pi.getURL(), pi.getMethod(), pi.getContentType(), pi.getState(), pi.getProgress(), pi.getExpected());
                    pl.progressStart(pe);
                }
            }
        }
    }

    public void unregisterSource(ProgressSource pi) {
        synchronized (this.progressSourceList) {
            if (this.progressSourceList.contains(pi)) {
                pi.close();
                this.progressSourceList.remove(pi);
                if (this.progressListenerList.size() > 0) {
                    ArrayList<ProgressListener> listeners = new ArrayList<>();
                    synchronized (this.progressListenerList) {
                        Iterator<ProgressListener> iter = this.progressListenerList.iterator();
                        while (iter.hasNext()) {
                            listeners.add(iter.next());
                        }
                    }
                    Iterator<ProgressListener> iter2 = listeners.iterator();
                    while (iter2.hasNext()) {
                        ProgressListener pl = iter2.next();
                        ProgressEvent pe = new ProgressEvent(pi, pi.getURL(), pi.getMethod(), pi.getContentType(), pi.getState(), pi.getProgress(), pi.getExpected());
                        pl.progressFinish(pe);
                    }
                }
            }
        }
    }

    public void updateProgress(ProgressSource pi) {
        synchronized (this.progressSourceList) {
            if (this.progressSourceList.contains(pi)) {
                if (this.progressListenerList.size() > 0) {
                    ArrayList<ProgressListener> listeners = new ArrayList<>();
                    synchronized (this.progressListenerList) {
                        Iterator<ProgressListener> iter = this.progressListenerList.iterator();
                        while (iter.hasNext()) {
                            listeners.add(iter.next());
                        }
                    }
                    Iterator<ProgressListener> iter2 = listeners.iterator();
                    while (iter2.hasNext()) {
                        ProgressListener pl = iter2.next();
                        ProgressEvent pe = new ProgressEvent(pi, pi.getURL(), pi.getMethod(), pi.getContentType(), pi.getState(), pi.getProgress(), pi.getExpected());
                        pl.progressUpdate(pe);
                    }
                }
            }
        }
    }

    public void addProgressListener(ProgressListener l) {
        synchronized (this.progressListenerList) {
            this.progressListenerList.add(l);
        }
    }

    public void removeProgressListener(ProgressListener l) {
        synchronized (this.progressListenerList) {
            this.progressListenerList.remove(l);
        }
    }
}
