package com.bytedance.pipeline;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.pipeline.Pipe;
import com.bytedance.pipeline.listener.EventListener;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
abstract class SubBranchInterceptor<IN, OUT> extends Interceptor<IN, OUT> {
    private Map<String, Branch> mBranches;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Map<String, Branch> getBranches() {
        return this.mBranches;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isMergeBranch(List<Pipe> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return !list2.isEmpty() && ((Pipe) ZeusTransformUtils.preCheckCast(list2.get(list2.size() - 1), Pipe.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).mInterceptorClz == MergeInterceptor.class;
    }

    @Override // com.bytedance.pipeline.Interceptor
    public final void initWithArgs(Object... objArr) {
        super.initWithArgs(objArr);
        if (objArr == null || objArr.length != 1 || objArr[0] == null) {
            throw new IllegalStateException("args error");
        }
        try {
            this.mBranches = (Map) ZeusTransformUtils.preCheckCast(objArr[0], Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (ClassCastException e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Builder {
        private Map<String, Branch> mBranches = new HashMap();
        private EventListener mEventListener;

        public Builder eventListener(EventListener eventListener) {
            this.mEventListener = eventListener;
            return this;
        }

        public Branch newBranch(String str) {
            if (this.mBranches.containsKey(str)) {
                throw new IllegalArgumentException("duplicated branch name");
            }
            Branch branch = new Branch();
            this.mBranches.put(str, branch);
            return branch;
        }

        public Pipe build(Class<? extends SubBranchInterceptor> cls) {
            return Pipe.Builder.obtain().interceptor(cls).args(this.mBranches).eventListener(this.mEventListener).build();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Branch {
        List<Pipe> mPipes = new ArrayList();

        public Branch pipe(Pipe pipe) {
            this.mPipes.add(pipe);
            return this;
        }

        public Branch pipes(List<Pipe> list) {
            this.mPipes.addAll((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return this;
        }
    }
}
