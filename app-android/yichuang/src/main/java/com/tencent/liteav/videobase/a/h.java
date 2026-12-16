package com.tencent.liteav.videobase.a;

import androidx.annotation.NonNull;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.n;
import com.tencent.liteav.videobase.utils.OpenGlUtils;
import com.tencent.liteav.videobase.utils.Rotation;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class h extends b {
    private static final String TAG = "TXCGPUImageFilterChain";
    private final List<b> mFilters = new ArrayList();
    private final Map<b, List<a>> mInterceptorsBeforeFilter = new HashMap();

    @NonNull
    private final List<a> mLastInterceptors = new ArrayList();
    private long mTimestamp = 0;
    private final FloatBuffer mNormalCubeVerticesBuffer = OpenGlUtils.createNormalCubeVerticesBuffer();
    private final FloatBuffer mNormalTextureCoordsBuffer = OpenGlUtils.createTextureCoordsBuffer(Rotation.NORMAL, false, false);

    private com.tencent.liteav.videobase.frame.d doIntercept(List<a> list, com.tencent.liteav.videobase.frame.d dVar) {
        if (list == null || list.isEmpty()) {
            return dVar;
        }
        com.tencent.liteav.videobase.frame.d dVar2 = null;
        Iterator<a> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            com.tencent.liteav.videobase.frame.d a = it.next().a(this.mTimestamp, dVar2 == null ? dVar : dVar2);
            if (a == null) {
                LiteavLog.e(TAG, "doIntercept return null value");
                break;
            }
            if (dVar2 != null && a != dVar2) {
                dVar2.release();
            }
            dVar2 = a;
        }
        return dVar2;
    }

    private com.tencent.liteav.videobase.frame.d doLastIntercept(com.tencent.liteav.videobase.frame.d dVar) {
        if (this.mLastInterceptors.isEmpty()) {
            return dVar;
        }
        if (dVar == null) {
            LiteavLog.e(TAG, "last interceptors intecept on surface.");
            return null;
        }
        return doIntercept(this.mLastInterceptors, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initFiltersAndInterceptors() {
        for (b bVar : this.mFilters) {
            if (!bVar.isInitialized()) {
                bVar.initialize(this.mTexturePool);
            }
        }
        for (List<a> list : this.mInterceptorsBeforeFilter.values()) {
            if (list != null && !list.isEmpty()) {
                for (a aVar : list) {
                    if (!aVar.a) {
                        aVar.a(this.mTexturePool);
                    }
                }
            }
        }
        for (a aVar2 : this.mLastInterceptors) {
            if (!aVar2.a) {
                aVar2.a(this.mTexturePool);
            }
        }
    }

    private void initFiltersAndInterceptorsOnDraw() {
        runOnDraw(i.a(this));
    }

    public synchronized void addFilter(b bVar) {
        if (bVar == null) {
            return;
        }
        if (!this.mLastInterceptors.isEmpty()) {
            if (this.mFilters.size() == 0) {
                this.mFilters.add(new b());
                LiteavLog.w(TAG, "add COPY filter to filter chain.");
            }
            this.mInterceptorsBeforeFilter.put(bVar, new ArrayList(this.mLastInterceptors));
            this.mLastInterceptors.clear();
        }
        this.mFilters.add(bVar);
        initFiltersAndInterceptorsOnDraw();
    }

    public synchronized void addInterceptor(a aVar) {
        if (aVar != null) {
            this.mLastInterceptors.add(aVar);
            initFiltersAndInterceptorsOnDraw();
        }
    }

    @Override // com.tencent.liteav.videobase.a.b
    public void onDraw(int i, com.tencent.liteav.videobase.frame.d dVar, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        if (isInitialized()) {
            runPendingOnDrawTasks();
            if (i == -1) {
                return;
            }
            List<b> list = this.mFilters;
            int size = list.size();
            com.tencent.liteav.videobase.frame.d dVar2 = null;
            int i2 = 0;
            while (i2 < size) {
                b bVar = list.get(i2);
                n outputSize = bVar.getOutputSize();
                if (dVar2 != null) {
                    com.tencent.liteav.videobase.frame.d doIntercept = doIntercept(this.mInterceptorsBeforeFilter.get(bVar), dVar2);
                    if (doIntercept != null && doIntercept != dVar2) {
                        dVar2.release();
                    }
                    if (doIntercept != null) {
                        doIntercept.a(dVar.d());
                    }
                    dVar2 = doIntercept;
                }
                boolean z = i2 < size + (-1);
                boolean z2 = z && !com.tencent.liteav.videobase.utils.d.a(this.mInterceptorsBeforeFilter.get(list.get(i2 + 1)));
                if (z && outputSize.equals(this.mOutputSize) && bVar.canBeSkipped() && (dVar2 != null || !z2)) {
                    bVar.onFilterBeenSkipped();
                } else {
                    com.tencent.liteav.videobase.frame.d a = z ? this.mTexturePool.a(outputSize.a, outputSize.b) : dVar;
                    OpenGlUtils.glViewport(0, 0, outputSize.a, outputSize.b);
                    int a2 = dVar2 == null ? i : dVar2.a();
                    if (i2 == 0) {
                        bVar.onDraw(a2, a, floatBuffer, floatBuffer2);
                    } else {
                        bVar.onDraw(a2, a, this.mNormalCubeVerticesBuffer, this.mNormalTextureCoordsBuffer);
                    }
                    if (dVar2 != null) {
                        dVar2.release();
                    }
                    if (a != null) {
                        a.a(dVar.d());
                    }
                    dVar2 = a;
                }
                i2++;
            }
            if (dVar2 != null && dVar2 != dVar) {
                dVar2.release();
            }
            com.tencent.liteav.videobase.frame.d doLastIntercept = doLastIntercept(dVar);
            if (doLastIntercept == null || doLastIntercept == dVar) {
                return;
            }
            OpenGlUtils.glViewport(0, 0, doLastIntercept.b(), doLastIntercept.c());
            super.onDraw(doLastIntercept.a(), dVar, this.mNormalCubeVerticesBuffer, this.mNormalTextureCoordsBuffer);
            doLastIntercept.release();
        }
    }

    @Override // com.tencent.liteav.videobase.a.b
    public void onInit(com.tencent.liteav.videobase.frame.e eVar) {
        super.onInit(eVar);
        initFiltersAndInterceptors();
    }

    @Override // com.tencent.liteav.videobase.a.b
    public void onOutputSizeChanged(int i, int i2) {
        super.onOutputSizeChanged(i, i2);
        Iterator<b> it = this.mFilters.iterator();
        while (it.hasNext()) {
            it.next().onOutputSizeChanged(i, i2);
        }
    }

    @Override // com.tencent.liteav.videobase.a.b
    public void onUninit() {
        super.onUninit();
        Iterator<b> it = this.mFilters.iterator();
        while (it.hasNext()) {
            it.next().uninitialize();
        }
        for (List<a> list : this.mInterceptorsBeforeFilter.values()) {
            if (list != null && !list.isEmpty()) {
                Iterator<a> it2 = list.iterator();
                while (it2.hasNext()) {
                    it2.next().a();
                }
            }
        }
        Iterator<a> it3 = this.mLastInterceptors.iterator();
        while (it3.hasNext()) {
            it3.next().a();
        }
    }

    public synchronized void removeAllFilterAndInterceptor() {
        this.mFilters.clear();
        this.mInterceptorsBeforeFilter.clear();
        this.mLastInterceptors.clear();
    }

    public void setTimestamp(long j) {
        this.mTimestamp = j;
    }
}
