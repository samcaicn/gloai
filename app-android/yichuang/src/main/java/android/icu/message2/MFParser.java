package android.icu.message2;

import android.icu.message2.MFDataModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class MFParser {
    private static final int EOF = -1;
    private static final Pattern RE_NUMBER_LITERAL = Pattern.compile("^-?(0|[1-9][0-9]*)(\\.[0-9]+)?([eE][+\\-]?[0-9]+)?");
    private final InputSource input;

    MFParser(String text) {
        this.input = new InputSource(text);
    }

    @Deprecated
    public static MFDataModel.Message parse(String input) throws MFParseException {
        return new MFParser(input).parseImpl();
    }

    private MFDataModel.Message parseImpl() throws MFParseException {
        MFDataModel.Message result;
        int cp = this.input.peekChar();
        if (cp == 46) {
            result = getComplexMessage();
        } else if (cp == 123) {
            this.input.readCodePoint();
            if (this.input.peekChar() == 123) {
                this.input.backup(1);
                MFDataModel.Pattern pattern = getQuotedPattern();
                result = new MFDataModel.PatternMessage(new ArrayList(), pattern);
            } else {
                this.input.backup(1);
                MFDataModel.Pattern pattern2 = getPattern();
                result = new MFDataModel.PatternMessage(new ArrayList(), pattern2);
            }
        } else {
            MFDataModel.Pattern pattern3 = getPattern();
            result = new MFDataModel.PatternMessage(new ArrayList(), pattern3);
        }
        skipOptionalWhitespaces();
        checkCondition(this.input.atEnd(), "Content detected after the end of the message.");
        new MFDataModelValidator(result).validate();
        return result;
    }

    private MFDataModel.Pattern getPattern() throws MFParseException {
        MFDataModel.Pattern pattern = new MFDataModel.Pattern();
        while (true) {
            MFDataModel.PatternPart part = getPatternPart();
            if (part != null) {
                pattern.parts.add(part);
            } else {
                return pattern;
            }
        }
    }

    private MFDataModel.PatternPart getPatternPart() throws MFParseException {
        int cp = this.input.peekChar();
        switch (cp) {
            case -1:
                return null;
            case 123:
                MFDataModel.Expression ph = getPlaceholder();
                return ph;
            case 125:
                return null;
            default:
                String plainText = getText();
                MFDataModel.StringPart sp = new MFDataModel.StringPart(plainText);
                return sp;
        }
    }

    private String getText() {
        StringBuilder result = new StringBuilder();
        while (true) {
            int cp = this.input.readCodePoint();
            switch (cp) {
                case -1:
                    return result.toString();
                case 46:
                case 64:
                case 124:
                    result.appendCodePoint(cp);
                    break;
                case 92:
                    int cp2 = this.input.readCodePoint();
                    if (cp2 != 92 && cp2 != 123) {
                        if (!((cp2 == 125) | (cp2 == 124))) {
                            result.appendCodePoint(92);
                            result.appendCodePoint(cp2);
                            break;
                        }
                    }
                    result.appendCodePoint(cp2);
                    break;
                default:
                    if (!StringUtils.isContentChar(cp) && !StringUtils.isWhitespace(cp)) {
                        this.input.backup(1);
                        return result.toString();
                    }
                    result.appendCodePoint(cp);
                    break;
                    break;
            }
        }
    }

    private MFDataModel.Expression getPlaceholder() throws MFParseException {
        MFDataModel.Expression result;
        if (this.input.peekChar() != 123) {
            return null;
        }
        this.input.readCodePoint();
        skipOptionalWhitespaces();
        int cp = this.input.peekChar();
        if (cp == 35 || cp == 47) {
            result = getMarkup();
        } else if (cp == 36) {
            result = getVariableExpression();
        } else if (StringUtils.isFunctionSigil(cp) || StringUtils.isPrivateAnnotationSigil(cp) || StringUtils.isReservedAnnotationSigil(cp)) {
            result = getAnnotationExpression();
        } else {
            result = getLiteralExpression();
        }
        skipOptionalWhitespaces();
        checkCondition(this.input.readCodePoint() == 125, "Unclosed placeholder");
        return result;
    }

    private MFDataModel.Annotation getAnnotation() throws MFParseException {
        int position = this.input.getPosition();
        skipOptionalWhitespaces();
        int cp = this.input.peekChar();
        switch (cp) {
            case 58:
                this.input.readCodePoint();
                String identifier = getIdentifier();
                checkCondition(identifier != null, "Annotation / function name missing");
                Map<String, MFDataModel.Option> options = getOptions();
                return new MFDataModel.FunctionAnnotation(identifier, options);
            case 125:
                return null;
            default:
                if (StringUtils.isReservedAnnotationSigil(cp) || StringUtils.isPrivateAnnotationSigil(cp)) {
                    String identifier2 = ((char) this.input.readCodePoint()) + getIdentifier();
                    String body = getReservedBody();
                    return new MFDataModel.UnsupportedAnnotation(identifier2 + body);
                }
                this.input.gotoPosition(position);
                return null;
        }
    }

    private MFDataModel.Annotation getMarkupAnnotation() throws MFParseException {
        skipOptionalWhitespaces();
        int cp = this.input.peekChar();
        switch (cp) {
            case 35:
            case 47:
                this.input.readCodePoint();
                String identifier = getIdentifier();
                checkCondition(identifier != null, "Annotation / function name missing");
                Map<String, MFDataModel.Option> options = getOptions();
                return new MFDataModel.FunctionAnnotation(identifier, options);
            case 125:
                return null;
            default:
                return null;
        }
    }

    private MFDataModel.Expression getLiteralExpression() throws MFParseException {
        MFDataModel.Literal literal = getLiteral();
        checkCondition(literal != null, "Literal expression expected.");
        MFDataModel.Annotation annotation = null;
        int wsCount = skipWhitespaces();
        if (wsCount > 0 && (annotation = getAnnotation()) == null) {
            this.input.backup(1);
        }
        List<MFDataModel.Attribute> attributes = getAttributes();
        return new MFDataModel.LiteralExpression(literal, annotation, attributes);
    }

    private MFDataModel.VariableExpression getVariableExpression() throws MFParseException {
        MFDataModel.VariableRef variableRef = getVariableRef();
        MFDataModel.Annotation annotation = getAnnotation();
        List<MFDataModel.Attribute> attributes = getAttributes();
        return new MFDataModel.VariableExpression(variableRef, annotation, attributes);
    }

    private MFDataModel.Expression getAnnotationExpression() throws MFParseException {
        MFDataModel.Annotation annotation = getAnnotation();
        List<MFDataModel.Attribute> attributes = getAttributes();
        if (annotation instanceof MFDataModel.FunctionAnnotation) {
            return new MFDataModel.FunctionExpression((MFDataModel.FunctionAnnotation) annotation, attributes);
        }
        if (annotation instanceof MFDataModel.UnsupportedAnnotation) {
            return new MFDataModel.UnsupportedExpression((MFDataModel.UnsupportedAnnotation) annotation, attributes);
        }
        error("Unexpected annotation : " + annotation);
        return null;
    }

    private MFDataModel.Markup getMarkup() throws MFParseException {
        int cp = this.input.peekChar();
        checkCondition(cp == 35 || cp == 47, "Should not happen. Expecting a markup.");
        MFDataModel.Markup.Kind kind = cp == 47 ? MFDataModel.Markup.Kind.CLOSE : MFDataModel.Markup.Kind.OPEN;
        MFDataModel.Annotation annotation = getMarkupAnnotation();
        List<MFDataModel.Attribute> attributes = getAttributes();
        if (this.input.peekChar() == 47) {
            kind = MFDataModel.Markup.Kind.STANDALONE;
            this.input.readCodePoint();
        }
        if (annotation instanceof MFDataModel.FunctionAnnotation) {
            MFDataModel.FunctionAnnotation fa = (MFDataModel.FunctionAnnotation) annotation;
            return new MFDataModel.Markup(kind, fa.name, fa.options, attributes);
        }
        return null;
    }

    private List<MFDataModel.Attribute> getAttributes() throws MFParseException {
        List<MFDataModel.Attribute> result = new ArrayList<>();
        while (true) {
            MFDataModel.Attribute attribute = getAttribute();
            if (attribute != null) {
                result.add(attribute);
            } else {
                return result;
            }
        }
    }

    private MFDataModel.Attribute getAttribute() throws MFParseException {
        int position = this.input.getPosition();
        if (skipWhitespaces() == 0) {
            this.input.gotoPosition(position);
            return null;
        }
        int cp = this.input.peekChar();
        if (cp == 64) {
            this.input.readCodePoint();
            String id = getIdentifier();
            int wsCount = skipWhitespaces();
            int cp2 = this.input.peekChar();
            MFDataModel.LiteralOrVariableRef literalOrVariable = null;
            if (cp2 == 61) {
                this.input.readCodePoint();
                skipOptionalWhitespaces();
                literalOrVariable = getLiteralOrVariableRef();
                checkCondition(literalOrVariable != null, "Attributes must have a value after `=`");
            } else {
                this.input.backup(wsCount);
            }
            return new MFDataModel.Attribute(id, literalOrVariable);
        }
        this.input.gotoPosition(position);
        return null;
    }

    private String getReservedBody() throws MFParseException {
        int cp;
        int spaceCount = skipWhitespaces();
        StringBuilder result = new StringBuilder();
        while (true) {
            cp = this.input.readCodePoint();
            if (StringUtils.isReservedChar(cp)) {
                result.appendCodePoint(cp);
            } else {
                boolean z = true;
                if (cp == 92) {
                    int cp2 = this.input.readCodePoint();
                    if (cp2 != 123 && cp2 != 124 && cp2 != 125) {
                        z = false;
                    }
                    checkCondition(z, "Invalid escape sequence. Only \\{, \\| and \\} are valid here.");
                    result.append(cp2);
                } else {
                    if (cp != 124) {
                        break;
                    }
                    this.input.backup(1);
                    MFDataModel.Literal quoted = getQuotedLiteral();
                    result.append(quoted.value);
                }
            }
        }
        if (cp == -1) {
            return result.toString();
        }
        if (result.length() == 0) {
            this.input.backup(spaceCount + 1);
            return "";
        }
        this.input.backup(1);
        return result.toString();
    }

    private String getIdentifier() throws MFParseException {
        String namespace = getName();
        if (namespace == null) {
            return null;
        }
        int cp = this.input.readCodePoint();
        if (cp == 58) {
            String name = getName();
            checkCondition(name != null, "Expected name after namespace '" + namespace + "'");
            return namespace + ":" + name;
        }
        this.input.backup(1);
        return namespace;
    }

    private Map<String, MFDataModel.Option> getOptions() throws MFParseException {
        Map<String, MFDataModel.Option> options = new LinkedHashMap<>();
        while (true) {
            MFDataModel.Option option = getOption();
            if (option != null) {
                if (options.containsKey(option.name)) {
                    error("Duplicated option '" + option.name + "'");
                }
                options.put(option.name, option);
            } else {
                return options;
            }
        }
    }

    private MFDataModel.Option getOption() throws MFParseException {
        int position = this.input.getPosition();
        skipOptionalWhitespaces();
        String identifier = getIdentifier();
        if (identifier == null) {
            this.input.gotoPosition(position);
            return null;
        }
        skipOptionalWhitespaces();
        int cp = this.input.readCodePoint();
        checkCondition(cp == 61, "Expected '='");
        MFDataModel.LiteralOrVariableRef litOrVar = getLiteralOrVariableRef();
        if (litOrVar == null) {
            error("Options must have a value. An empty string should be quoted.");
        }
        return new MFDataModel.Option(identifier, litOrVar);
    }

    private MFDataModel.LiteralOrVariableRef getLiteralOrVariableRef() throws MFParseException {
        int cp = this.input.peekChar();
        if (cp == 36) {
            return getVariableRef();
        }
        return getLiteral();
    }

    private MFDataModel.Literal getLiteral() throws MFParseException {
        int cp = this.input.readCodePoint();
        switch (cp) {
            case 124:
                this.input.backup(1);
                MFDataModel.Literal ql = getQuotedLiteral();
                return ql;
            default:
                this.input.backup(1);
                MFDataModel.Literal unql = getUnQuotedLiteral();
                return unql;
        }
    }

    private MFDataModel.VariableRef getVariableRef() throws MFParseException {
        int cp = this.input.readCodePoint();
        if (cp != 36) {
            checkCondition(cp == 36, "We can't get here");
        }
        String name = getName();
        checkCondition(name != null, "Invalid variable reference following $");
        return new MFDataModel.VariableRef(name);
    }

    private MFDataModel.Literal getQuotedLiteral() throws MFParseException {
        int cp;
        StringBuilder result = new StringBuilder();
        checkCondition(this.input.readCodePoint() == 124, "expected starting '|'");
        while (true) {
            cp = this.input.readCodePoint();
            if (cp == -1) {
                break;
            }
            if (StringUtils.isQuotedChar(cp)) {
                result.appendCodePoint(cp);
            } else {
                if (cp != 92) {
                    break;
                }
                checkCondition(this.input.readCodePoint() == 124, "Invalid escape sequence, only \"\\|\" is valid here");
                result.appendCodePoint(124);
            }
        }
        checkCondition(cp == 124, "expected ending '|'");
        return new MFDataModel.Literal(result.toString());
    }

    private MFDataModel.Literal getUnQuotedLiteral() throws MFParseException {
        String name = getName();
        if (name != null) {
            return new MFDataModel.Literal(name);
        }
        return getNumberLiteral();
    }

    private MFDataModel.Literal getNumberLiteral() {
        String numberString = peekWithRegExp(RE_NUMBER_LITERAL);
        if (numberString != null) {
            return new MFDataModel.Literal(numberString);
        }
        return null;
    }

    private void skipMandatoryWhitespaces() throws MFParseException {
        int count = skipWhitespaces();
        checkCondition(count > 0, "Space expected");
    }

    private void skipOptionalWhitespaces() {
        skipWhitespaces();
    }

    private int skipWhitespaces() {
        int skipCount = 0;
        while (true) {
            int cp = this.input.readCodePoint();
            if (cp == -1) {
                return skipCount;
            }
            if (!StringUtils.isWhitespace(cp)) {
                this.input.backup(1);
                return skipCount;
            }
            skipCount++;
        }
    }

    private MFDataModel.Message getComplexMessage() throws MFParseException {
        List<MFDataModel.Declaration> declarations = new ArrayList<>();
        boolean foundMatch = false;
        while (true) {
            MFDataModel.Declaration declaration = getDeclaration();
            if (declaration == null) {
                break;
            }
            if (declaration instanceof MatchDeclaration) {
                foundMatch = true;
                break;
            }
            declarations.add(declaration);
        }
        if (foundMatch) {
            return getMatch(declarations);
        }
        skipOptionalWhitespaces();
        int cp = this.input.peekChar();
        if (cp == -1) {
            return new MFDataModel.PatternMessage(declarations, null);
        }
        MFDataModel.Pattern pattern = getQuotedPattern();
        return new MFDataModel.PatternMessage(declarations, pattern);
    }

    private MFDataModel.SelectMessage getMatch(List<MFDataModel.Declaration> declarations) throws MFParseException {
        List<MFDataModel.Expression> expressions = new ArrayList<>();
        while (true) {
            skipMandatoryWhitespaces();
            MFDataModel.Expression expression = getPlaceholder();
            if (expression == null) {
                break;
            }
            checkCondition(!(expression instanceof MFDataModel.Markup), "Cannot do selection on markup");
            expressions.add(expression);
        }
        checkCondition(!expressions.isEmpty(), "There should be at least one selector expression.");
        List<MFDataModel.Variant> variants = new ArrayList<>();
        while (true) {
            MFDataModel.Variant variant = getVariant();
            if (variant != null) {
                variants.add(variant);
            } else {
                return new MFDataModel.SelectMessage(declarations, expressions, variants);
            }
        }
    }

    private MFDataModel.Variant getVariant() throws MFParseException {
        List<MFDataModel.LiteralOrCatchallKey> keys = new ArrayList<>();
        while (true) {
            MFDataModel.LiteralOrCatchallKey key = getKey(!keys.isEmpty());
            if (key == null) {
                break;
            }
            keys.add(key);
        }
        skipOptionalWhitespaces();
        if (this.input.atEnd()) {
            checkCondition(keys.isEmpty(), "After selector keys it is mandatory to have a pattern.");
            return null;
        }
        MFDataModel.Pattern pattern = getQuotedPattern();
        return new MFDataModel.Variant(keys, pattern);
    }

    private MFDataModel.LiteralOrCatchallKey getKey(boolean requireSpaces) throws MFParseException {
        if (requireSpaces) {
            skipMandatoryWhitespaces();
        } else {
            skipOptionalWhitespaces();
        }
        int cp = this.input.peekChar();
        if (cp == 42) {
            this.input.readCodePoint();
            return new MFDataModel.CatchallKey();
        }
        if (cp == -1) {
            return null;
        }
        return getLiteral();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class MatchDeclaration implements MFDataModel.Declaration {
        private MatchDeclaration() {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private MFDataModel.Declaration getDeclaration() throws MFParseException {
        char c;
        int position = this.input.getPosition();
        skipOptionalWhitespaces();
        int cp = this.input.readCodePoint();
        if (cp != 46) {
            this.input.gotoPosition(position);
            return null;
        }
        String declName = getName();
        checkCondition(declName != null, "Expected a declaration after the '.'");
        switch (declName.hashCode()) {
            case 100358090:
                if (declName.equals("input")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 103145323:
                if (declName.equals("local")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 103668165:
                if (declName.equals("match")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                skipMandatoryWhitespaces();
                MFDataModel.Expression expression = getPlaceholder();
                String inputVarName = null;
                if (expression instanceof MFDataModel.VariableExpression) {
                    inputVarName = ((MFDataModel.VariableExpression) expression).arg.name;
                }
                if (expression instanceof MFDataModel.VariableExpression) {
                    return new MFDataModel.InputDeclaration(inputVarName, (MFDataModel.VariableExpression) expression);
                }
                return null;
            case 1:
                skipMandatoryWhitespaces();
                MFDataModel.LiteralOrVariableRef varName = getVariableRef();
                skipOptionalWhitespaces();
                int cp2 = this.input.readCodePoint();
                checkCondition(cp2 == 61, declName);
                skipOptionalWhitespaces();
                MFDataModel.Expression expression2 = getPlaceholder();
                if (varName instanceof MFDataModel.VariableRef) {
                    return new MFDataModel.LocalDeclaration(((MFDataModel.VariableRef) varName).name, expression2);
                }
                return null;
            case 2:
                return new MatchDeclaration();
            default:
                skipOptionalWhitespaces();
                String body = getReservedBody();
                List<MFDataModel.Expression> expressions = new ArrayList<>();
                while (true) {
                    skipOptionalWhitespaces();
                    MFDataModel.Expression expression3 = getPlaceholder();
                    if (expression3 instanceof MFDataModel.VariableExpression) {
                        expressions.add(expression3);
                    } else {
                        return new MFDataModel.UnsupportedStatement(declName, body, expressions);
                    }
                }
        }
    }

    private MFDataModel.Pattern getQuotedPattern() throws MFParseException {
        int cp = this.input.readCodePoint();
        checkCondition(cp == 123, "Expected { for a complex body");
        int cp2 = this.input.readCodePoint();
        checkCondition(cp2 == 123, "Expected second { for a complex body");
        MFDataModel.Pattern pattern = getPattern();
        int cp3 = this.input.readCodePoint();
        checkCondition(cp3 == 125, "Expected } to end a complex body");
        int cp4 = this.input.readCodePoint();
        checkCondition(cp4 == 125, "Expected second } to end a complex body");
        return pattern;
    }

    private String getName() throws MFParseException {
        int cp;
        StringBuilder result = new StringBuilder();
        int cp2 = this.input.readCodePoint();
        checkCondition(cp2 != -1, "Expected name or namespace.");
        if (!StringUtils.isNameStart(cp2)) {
            this.input.backup(1);
            return null;
        }
        result.appendCodePoint(cp2);
        while (true) {
            cp = this.input.readCodePoint();
            if (!StringUtils.isNameChar(cp)) {
                break;
            }
            result.appendCodePoint(cp);
        }
        if (cp != -1) {
            this.input.backup(1);
        }
        return result.toString();
    }

    private void checkCondition(boolean condition, String message) throws MFParseException {
        if (!condition) {
            error(message);
        }
    }

    private void error(String message) throws MFParseException {
        StringBuilder finalMsg = new StringBuilder();
        if (this.input == null) {
            finalMsg.append("Parse error: ");
            finalMsg.append(message);
        } else {
            int position = this.input.getPosition();
            finalMsg.append("Parse error [" + this.input.getPosition() + "]: ");
            finalMsg.append(message);
            finalMsg.append("\n");
            if (position != -1) {
                finalMsg.append(this.input.buffer.substring(0, position));
                finalMsg.append("^^^");
                finalMsg.append(this.input.buffer.substring(position));
            } else {
                finalMsg.append(this.input.buffer);
                finalMsg.append("^^^");
            }
        }
        throw new MFParseException(finalMsg.toString(), this.input.getPosition());
    }

    private String peekWithRegExp(Pattern pattern) {
        StringView sv = new StringView(this.input.buffer, this.input.getPosition());
        Matcher m = pattern.matcher(sv);
        boolean found = m.find();
        if (found) {
            this.input.skip(m.group().length());
            return m.group();
        }
        return null;
    }
}
