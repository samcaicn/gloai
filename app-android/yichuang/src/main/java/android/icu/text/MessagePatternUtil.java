package android.icu.text;

import android.icu.text.MessagePattern;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class MessagePatternUtil {
    private MessagePatternUtil() {
    }

    public static MessageNode buildMessageNode(String patternString) {
        return buildMessageNode(new MessagePattern(patternString));
    }

    public static MessageNode buildMessageNode(MessagePattern pattern) {
        int limit = pattern.countParts() - 1;
        if (limit < 0) {
            throw new IllegalArgumentException("The MessagePattern is empty");
        }
        if (pattern.getPartType(0) != MessagePattern.Part.Type.MSG_START) {
            throw new IllegalArgumentException("The MessagePattern does not represent a MessageFormat pattern");
        }
        return buildMessageNode(pattern, 0, limit);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class Node {
        private Node() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class MessageNode extends Node {
        private volatile List<MessageContentsNode> list;

        public List<MessageContentsNode> getContents() {
            return this.list;
        }

        public String toString() {
            return this.list.toString();
        }

        private MessageNode() {
            super();
            this.list = new ArrayList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addContentsNode(MessageContentsNode node) {
            if ((node instanceof TextNode) && !this.list.isEmpty()) {
                MessageContentsNode lastNode = this.list.get(this.list.size() - 1);
                if (lastNode instanceof TextNode) {
                    TextNode textNode = (TextNode) lastNode;
                    textNode.text += ((TextNode) node).text;
                    return;
                }
            }
            this.list.add(node);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public MessageNode freeze() {
            this.list = Collections.unmodifiableList(this.list);
            return this;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class MessageContentsNode extends Node {
        private Type type;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
        public enum Type {
            TEXT,
            ARG,
            REPLACE_NUMBER
        }

        /* renamed from: -$$Nest$smcreateReplaceNumberNode, reason: not valid java name */
        static /* bridge */ /* synthetic */ MessageContentsNode m310$$Nest$smcreateReplaceNumberNode() {
            return createReplaceNumberNode();
        }

        public Type getType() {
            return this.type;
        }

        public String toString() {
            return "{REPLACE_NUMBER}";
        }

        private MessageContentsNode(Type type) {
            super();
            this.type = type;
        }

        private static MessageContentsNode createReplaceNumberNode() {
            return new MessageContentsNode(Type.REPLACE_NUMBER);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class TextNode extends MessageContentsNode {
        private String text;

        public String getText() {
            return this.text;
        }

        @Override // android.icu.text.MessagePatternUtil.MessageContentsNode
        public String toString() {
            return "«" + this.text + "»";
        }

        private TextNode(String text) {
            super(MessageContentsNode.Type.TEXT);
            this.text = text;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class ArgNode extends MessageContentsNode {
        private MessagePattern.ArgType argType;
        private ComplexArgStyleNode complexStyle;
        private String name;
        private int number;
        private String style;
        private String typeName;

        /* renamed from: -$$Nest$smcreateArgNode, reason: not valid java name */
        static /* bridge */ /* synthetic */ ArgNode m305$$Nest$smcreateArgNode() {
            return createArgNode();
        }

        public MessagePattern.ArgType getArgType() {
            return this.argType;
        }

        public String getName() {
            return this.name;
        }

        public int getNumber() {
            return this.number;
        }

        public String getTypeName() {
            return this.typeName;
        }

        public String getSimpleStyle() {
            return this.style;
        }

        public ComplexArgStyleNode getComplexStyle() {
            return this.complexStyle;
        }

        @Override // android.icu.text.MessagePatternUtil.MessageContentsNode
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append('{').append(this.name);
            if (this.argType != MessagePattern.ArgType.NONE) {
                sb.append(',').append(this.typeName);
                if (this.argType == MessagePattern.ArgType.SIMPLE) {
                    if (this.style != null) {
                        sb.append(',').append(this.style);
                    }
                } else {
                    sb.append(',').append(this.complexStyle.toString());
                }
            }
            return sb.append('}').toString();
        }

        private ArgNode() {
            super(MessageContentsNode.Type.ARG);
            this.number = -1;
        }

        private static ArgNode createArgNode() {
            return new ArgNode();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class ComplexArgStyleNode extends Node {
        private MessagePattern.ArgType argType;
        private boolean explicitOffset;
        private volatile List<VariantNode> list;
        private double offset;

        public MessagePattern.ArgType getArgType() {
            return this.argType;
        }

        public boolean hasExplicitOffset() {
            return this.explicitOffset;
        }

        public double getOffset() {
            return this.offset;
        }

        public List<VariantNode> getVariants() {
            return this.list;
        }

        public VariantNode getVariantsByType(List<VariantNode> numericVariants, List<VariantNode> keywordVariants) {
            if (numericVariants != null) {
                numericVariants.clear();
            }
            keywordVariants.clear();
            VariantNode other = null;
            for (VariantNode variant : this.list) {
                if (variant.isSelectorNumeric()) {
                    numericVariants.add(variant);
                } else if (PluralRules.KEYWORD_OTHER.equals(variant.getSelector())) {
                    if (other == null) {
                        other = variant;
                    }
                } else {
                    keywordVariants.add(variant);
                }
            }
            return other;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append('(').append(this.argType.toString()).append(" style) ");
            if (hasExplicitOffset()) {
                sb.append("offset:").append(this.offset).append(' ');
            }
            return sb.append(this.list.toString()).toString();
        }

        private ComplexArgStyleNode(MessagePattern.ArgType argType) {
            super();
            this.list = new ArrayList();
            this.argType = argType;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addVariant(VariantNode variant) {
            this.list.add(variant);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public ComplexArgStyleNode freeze() {
            this.list = Collections.unmodifiableList(this.list);
            return this;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class VariantNode extends Node {
        private MessageNode msgNode;
        private double numericValue;
        private String selector;

        public String getSelector() {
            return this.selector;
        }

        public boolean isSelectorNumeric() {
            return this.numericValue != -1.23456789E8d;
        }

        public double getSelectorValue() {
            return this.numericValue;
        }

        public MessageNode getMessage() {
            return this.msgNode;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            if (isSelectorNumeric()) {
                sb.append(this.numericValue).append(" (").append(this.selector).append(") {");
            } else {
                sb.append(this.selector).append(" {");
            }
            return sb.append(this.msgNode.toString()).append('}').toString();
        }

        private VariantNode() {
            super();
            this.numericValue = -1.23456789E8d;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static MessageNode buildMessageNode(MessagePattern messagePattern, int i, int i2) {
        int limit = messagePattern.getPart(i).getLimit();
        Object[] objArr = 0;
        MessageNode messageNode = new MessageNode();
        int i3 = i + 1;
        while (true) {
            MessagePattern.Part part = messagePattern.getPart(i3);
            int index = part.getIndex();
            if (limit < index) {
                messageNode.addContentsNode(new TextNode(messagePattern.getPatternString().substring(limit, index)));
            }
            if (i3 != i2) {
                MessagePattern.Part.Type type = part.getType();
                if (type == MessagePattern.Part.Type.ARG_START) {
                    int limitPartIndex = messagePattern.getLimitPartIndex(i3);
                    messageNode.addContentsNode(buildArgNode(messagePattern, i3, limitPartIndex));
                    i3 = limitPartIndex;
                    part = messagePattern.getPart(i3);
                } else if (type == MessagePattern.Part.Type.REPLACE_NUMBER) {
                    messageNode.addContentsNode(MessageContentsNode.m310$$Nest$smcreateReplaceNumberNode());
                }
                limit = part.getLimit();
                i3++;
            } else {
                return messageNode.freeze();
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0088, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.icu.text.MessagePatternUtil.ArgNode buildArgNode(android.icu.text.MessagePattern r5, int r6, int r7) {
        /*
            android.icu.text.MessagePatternUtil$ArgNode r0 = android.icu.text.MessagePatternUtil.ArgNode.m305$$Nest$smcreateArgNode()
            android.icu.text.MessagePattern$Part r1 = r5.getPart(r6)
            android.icu.text.MessagePattern$ArgType r2 = r1.getArgType()
            android.icu.text.MessagePatternUtil.ArgNode.m299$$Nest$fputargType(r0, r2)
            int r6 = r6 + 1
            android.icu.text.MessagePattern$Part r1 = r5.getPart(r6)
            java.lang.String r3 = r5.getSubstring(r1)
            android.icu.text.MessagePatternUtil.ArgNode.m301$$Nest$fputname(r0, r3)
            android.icu.text.MessagePattern$Part$Type r3 = r1.getType()
            android.icu.text.MessagePattern$Part$Type r4 = android.icu.text.MessagePattern.Part.Type.ARG_NUMBER
            if (r3 != r4) goto L2b
            int r3 = r1.getValue()
            android.icu.text.MessagePatternUtil.ArgNode.m302$$Nest$fputnumber(r0, r3)
        L2b:
            int r6 = r6 + 1
            int[] r3 = android.icu.text.MessagePatternUtil.AnonymousClass1.$SwitchMap$android$icu$text$MessagePattern$ArgType
            int r4 = r2.ordinal()
            r3 = r3[r4]
            switch(r3) {
                case 1: goto L6d;
                case 2: goto L60;
                case 3: goto L53;
                case 4: goto L46;
                case 5: goto L39;
                default: goto L38;
            }
        L38:
            goto L88
        L39:
            java.lang.String r3 = "selectordinal"
            android.icu.text.MessagePatternUtil.ArgNode.m304$$Nest$fputtypeName(r0, r3)
            android.icu.text.MessagePatternUtil$ComplexArgStyleNode r3 = buildPluralStyleNode(r5, r6, r7, r2)
            android.icu.text.MessagePatternUtil.ArgNode.m300$$Nest$fputcomplexStyle(r0, r3)
            goto L88
        L46:
            java.lang.String r3 = "select"
            android.icu.text.MessagePatternUtil.ArgNode.m304$$Nest$fputtypeName(r0, r3)
            android.icu.text.MessagePatternUtil$ComplexArgStyleNode r3 = buildSelectStyleNode(r5, r6, r7)
            android.icu.text.MessagePatternUtil.ArgNode.m300$$Nest$fputcomplexStyle(r0, r3)
            goto L88
        L53:
            java.lang.String r3 = "plural"
            android.icu.text.MessagePatternUtil.ArgNode.m304$$Nest$fputtypeName(r0, r3)
            android.icu.text.MessagePatternUtil$ComplexArgStyleNode r3 = buildPluralStyleNode(r5, r6, r7, r2)
            android.icu.text.MessagePatternUtil.ArgNode.m300$$Nest$fputcomplexStyle(r0, r3)
            goto L88
        L60:
            java.lang.String r3 = "choice"
            android.icu.text.MessagePatternUtil.ArgNode.m304$$Nest$fputtypeName(r0, r3)
            android.icu.text.MessagePatternUtil$ComplexArgStyleNode r3 = buildChoiceStyleNode(r5, r6, r7)
            android.icu.text.MessagePatternUtil.ArgNode.m300$$Nest$fputcomplexStyle(r0, r3)
            goto L88
        L6d:
            int r3 = r6 + 1
            android.icu.text.MessagePattern$Part r6 = r5.getPart(r6)
            java.lang.String r6 = r5.getSubstring(r6)
            android.icu.text.MessagePatternUtil.ArgNode.m304$$Nest$fputtypeName(r0, r6)
            if (r3 >= r7) goto L87
            android.icu.text.MessagePattern$Part r6 = r5.getPart(r3)
            java.lang.String r6 = r5.getSubstring(r6)
            android.icu.text.MessagePatternUtil.ArgNode.m303$$Nest$fputstyle(r0, r6)
        L87:
            r6 = r3
        L88:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.text.MessagePatternUtil.buildArgNode(android.icu.text.MessagePattern, int, int):android.icu.text.MessagePatternUtil$ArgNode");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static ComplexArgStyleNode buildChoiceStyleNode(MessagePattern messagePattern, int i, int i2) {
        Object[] objArr = 0;
        ComplexArgStyleNode complexArgStyleNode = new ComplexArgStyleNode(MessagePattern.ArgType.CHOICE);
        while (i < i2) {
            int i3 = i;
            double numericValue = messagePattern.getNumericValue(messagePattern.getPart(i));
            int i4 = i + 2;
            int limitPartIndex = messagePattern.getLimitPartIndex(i4);
            VariantNode variantNode = new VariantNode();
            variantNode.selector = messagePattern.getSubstring(messagePattern.getPart(i3 + 1));
            variantNode.numericValue = numericValue;
            variantNode.msgNode = buildMessageNode(messagePattern, i4, limitPartIndex);
            complexArgStyleNode.addVariant(variantNode);
            i = limitPartIndex + 1;
        }
        return complexArgStyleNode.freeze();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static ComplexArgStyleNode buildPluralStyleNode(MessagePattern messagePattern, int i, int i2, MessagePattern.ArgType argType) {
        Object[] objArr = 0;
        ComplexArgStyleNode complexArgStyleNode = new ComplexArgStyleNode(argType);
        MessagePattern.Part part = messagePattern.getPart(i);
        if (part.getType().hasNumericValue()) {
            complexArgStyleNode.explicitOffset = true;
            complexArgStyleNode.offset = messagePattern.getNumericValue(part);
            i++;
        }
        while (i < i2) {
            int i3 = i + 1;
            MessagePattern.Part part2 = messagePattern.getPart(i);
            double d = -1.23456789E8d;
            MessagePattern.Part part3 = messagePattern.getPart(i3);
            if (part3.getType().hasNumericValue()) {
                d = messagePattern.getNumericValue(part3);
                i3++;
            }
            int limitPartIndex = messagePattern.getLimitPartIndex(i3);
            VariantNode variantNode = new VariantNode();
            variantNode.selector = messagePattern.getSubstring(part2);
            variantNode.numericValue = d;
            variantNode.msgNode = buildMessageNode(messagePattern, i3, limitPartIndex);
            complexArgStyleNode.addVariant(variantNode);
            i = limitPartIndex + 1;
        }
        return complexArgStyleNode.freeze();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static ComplexArgStyleNode buildSelectStyleNode(MessagePattern messagePattern, int i, int i2) {
        Object[] objArr = 0;
        ComplexArgStyleNode complexArgStyleNode = new ComplexArgStyleNode(MessagePattern.ArgType.SELECT);
        while (i < i2) {
            int i3 = i + 1;
            MessagePattern.Part part = messagePattern.getPart(i);
            int limitPartIndex = messagePattern.getLimitPartIndex(i3);
            VariantNode variantNode = new VariantNode();
            variantNode.selector = messagePattern.getSubstring(part);
            variantNode.msgNode = buildMessageNode(messagePattern, i3, limitPartIndex);
            complexArgStyleNode.addVariant(variantNode);
            i = limitPartIndex + 1;
        }
        return complexArgStyleNode.freeze();
    }
}
