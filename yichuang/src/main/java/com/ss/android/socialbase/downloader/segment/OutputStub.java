package com.ss.android.socialbase.downloader.segment;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class OutputStub implements IOutput {
    private final IOutput output;
    private final IOutput target;

    /* JADX INFO: Access modifiers changed from: package-private */
    public OutputStub(IOutput iOutput, IOutput iOutput2) {
        IOutput iOutput3 = (IOutput) ZeusTransformUtils.wrapperContextForParams(iOutput, IOutput.class, "com.byted.broadcast.lite");
        IOutput iOutput4 = (IOutput) ZeusTransformUtils.wrapperContextForParams(iOutput2, IOutput.class, "com.byted.broadcast.lite");
        this.output = iOutput3;
        this.target = iOutput4;
    }

    @Override // com.ss.android.socialbase.downloader.segment.IOutput
    public void write(Buffer buffer) throws IOException {
        buffer.output = this.target;
        this.output.write(buffer);
    }
}
