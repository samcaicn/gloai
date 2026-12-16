package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import android.os.Build;
import com.airbnb.lottie.model.content.MergePaths;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class MergePathsContent implements GreedyContent, PathContent {
    private final MergePaths mergePaths;
    private final String name;
    private final Path firstPath = new Path();
    private final Path remainderPath = new Path();
    private final Path path = new Path();
    private final List<PathContent> pathContents = new ArrayList();

    public MergePathsContent(MergePaths mergePaths) {
        if (Build.VERSION.SDK_INT < 19) {
            throw new IllegalStateException("Merge paths are not supported pre-KitKat.");
        }
        this.name = mergePaths.getName();
        this.mergePaths = mergePaths;
    }

    @Override // com.airbnb.lottie.animation.content.GreedyContent
    public void absorbContent(ListIterator<Content> listIterator) {
        ListIterator listIterator2 = (ListIterator) ZeusTransformUtils.wrapperContextForParams(listIterator, ListIterator.class, "com.byted.broadcast.lite");
        while (listIterator2.hasPrevious() && listIterator2.previous() != this) {
        }
        while (listIterator2.hasPrevious()) {
            Content content = (Content) ZeusTransformUtils.preCheckCast(listIterator2.previous(), Content.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(content, PathContent.class)) {
                this.pathContents.add((PathContent) ZeusTransformUtils.preCheckCast(content, PathContent.class, "com.byted.broadcast.lite"));
                listIterator2.remove();
            }
        }
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public void setContents(List<Content> list, List<Content> list2) {
        List<Content> list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List<Content> list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        for (int i = 0; i < this.pathContents.size(); i++) {
            ((PathContent) ZeusTransformUtils.preCheckCast(this.pathContents.get(i), PathContent.class, "com.byted.broadcast.lite")).setContents(list3, list4);
        }
    }

    @Override // com.airbnb.lottie.animation.content.PathContent
    public Path getPath() {
        this.path.reset();
        int i = AnonymousClass1.$SwitchMap$com$airbnb$lottie$model$content$MergePaths$MergePathsMode[this.mergePaths.getMode().ordinal()];
        if (i == 1) {
            addPaths();
        } else if (i == 2) {
            opFirstPathWithRest(Path.Op.UNION);
        } else if (i == 3) {
            opFirstPathWithRest(Path.Op.REVERSE_DIFFERENCE);
        } else if (i == 4) {
            opFirstPathWithRest(Path.Op.INTERSECT);
        } else if (i == 5) {
            opFirstPathWithRest(Path.Op.XOR);
        }
        return this.path;
    }

    /* renamed from: com.airbnb.lottie.animation.content.MergePathsContent$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$airbnb$lottie$model$content$MergePaths$MergePathsMode;

        static {
            int[] iArr = new int[MergePaths.MergePathsMode.values().length];
            $SwitchMap$com$airbnb$lottie$model$content$MergePaths$MergePathsMode = iArr;
            try {
                iArr[MergePaths.MergePathsMode.Merge.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$content$MergePaths$MergePathsMode[MergePaths.MergePathsMode.Add.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$content$MergePaths$MergePathsMode[MergePaths.MergePathsMode.Subtract.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$content$MergePaths$MergePathsMode[MergePaths.MergePathsMode.Intersect.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$content$MergePaths$MergePathsMode[MergePaths.MergePathsMode.ExcludeIntersections.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.name;
    }

    private void addPaths() {
        for (int i = 0; i < this.pathContents.size(); i++) {
            this.path.addPath(((PathContent) ZeusTransformUtils.preCheckCast(this.pathContents.get(i), PathContent.class, "com.byted.broadcast.lite")).getPath());
        }
    }

    private void opFirstPathWithRest(Path.Op op) {
        this.remainderPath.reset();
        this.firstPath.reset();
        for (int size = this.pathContents.size() - 1; size >= 1; size--) {
            PathContent pathContent = (PathContent) ZeusTransformUtils.preCheckCast(this.pathContents.get(size), PathContent.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(pathContent, ContentGroup.class)) {
                List<PathContent> pathList = ((ContentGroup) ZeusTransformUtils.preCheckCast(pathContent, ContentGroup.class, "com.byted.broadcast.lite")).getPathList();
                for (int size2 = pathList.size() - 1; size2 >= 0; size2--) {
                    Path path = ((PathContent) ZeusTransformUtils.preCheckCast(pathList.get(size2), PathContent.class, "com.byted.broadcast.lite")).getPath();
                    path.transform(((ContentGroup) ZeusTransformUtils.preCheckCast(pathContent, ContentGroup.class, "com.byted.broadcast.lite")).getTransformationMatrix());
                    this.remainderPath.addPath(path);
                }
            } else {
                this.remainderPath.addPath(pathContent.getPath());
            }
        }
        PathContent pathContent2 = (PathContent) ZeusTransformUtils.preCheckCast(this.pathContents.get(0), PathContent.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(pathContent2, ContentGroup.class)) {
            List<PathContent> pathList2 = ((ContentGroup) ZeusTransformUtils.preCheckCast(pathContent2, ContentGroup.class, "com.byted.broadcast.lite")).getPathList();
            for (int i = 0; i < pathList2.size(); i++) {
                Path path2 = ((PathContent) ZeusTransformUtils.preCheckCast(pathList2.get(i), PathContent.class, "com.byted.broadcast.lite")).getPath();
                path2.transform(((ContentGroup) ZeusTransformUtils.preCheckCast(pathContent2, ContentGroup.class, "com.byted.broadcast.lite")).getTransformationMatrix());
                this.firstPath.addPath(path2);
            }
        } else {
            this.firstPath.set(pathContent2.getPath());
        }
        this.path.op(this.firstPath, this.remainderPath, op);
    }
}
