package kotlin.io;

import com.ss.ttm.player.MediaPlayer;
import java.io.File;
import kotlin.Metadata;

/* compiled from: FileTreeWalk.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a\n\u0010\u0005\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0006\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0007"}, d2 = {"walk", "Lkotlin/io/FileTreeWalk;", "Ljava/io/File;", "direction", "Lkotlin/io/FileWalkDirection;", "walkBottomUp", "walkTopDown", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xi = MediaPlayer.MEDIA_PLAYER_DEFAULT_RENDER, xs = "kotlin/io/FilesKt")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class k extends j {
    public static final FileTreeWalk a(File file, FileWalkDirection direction) {
        kotlin.jvm.internal.l.e(file, "<this>");
        kotlin.jvm.internal.l.e(direction, "direction");
        return new FileTreeWalk(file, direction);
    }

    public static final FileTreeWalk b(File file) {
        kotlin.jvm.internal.l.e(file, "<this>");
        return h.a(file, FileWalkDirection.BOTTOM_UP);
    }
}
