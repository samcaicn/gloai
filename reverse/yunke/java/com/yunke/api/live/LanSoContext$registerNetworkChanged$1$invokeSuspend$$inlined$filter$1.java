package com.yunke.api.live;
public final class LanSoContext$registerNetworkChanged$1$invokeSuspend$$inlined$filter$1 implements kotlinx.coroutines.flow.c {
    final synthetic kotlinx.coroutines.flow.c $this_unsafeTransform$inlined;

    public LanSoContext$registerNetworkChanged$1$invokeSuspend$$inlined$filter$1(kotlinx.coroutines.flow.c p1)
    {
        this.$this_unsafeTransform$inlined = p1;
        return;
    }

    public Object collect(kotlinx.coroutines.flow.d p2, kotlin.coroutines.c p3)
    {
        kotlin.l v1_2 = this.$this_unsafeTransform$inlined.collect(new com.yunke.api.live.LanSoContext$registerNetworkChanged$1$invokeSuspend$$inlined$filter$1$2(p2), p3);
        if (v1_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v1_2;
        }
    }
}
