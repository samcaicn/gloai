package com.yunke.whats4b.util;
public class HTMLUtil {
    private static final String regEx_href = " <[aA].*?> ";
    private static final String regEx_href1 = " </[aA]> ";
    private static final String regEx_html = "<[^>]+>";
    private static final String regEx_script = "<script[^>]*?>[\\s\\S]*?<\\/script>";
    private static final String regEx_space = "\\s*|\t|\r|\n";
    private static final String regEx_style = "<style[^>]*?>[\\s\\S]*?<\\/style>";
    private static final String regEx_w = "<w[^>]*?>[\\s\\S]*?<\\/w[^>]*?>";

    public HTMLUtil()
    {
        return;
    }

    public static String delHTMLTag(String p6)
    {
        if ((!p6.contains("<msg>")) || ((!p6.contains("</msg>")) || ((!p6.contains("<title>")) || (!p6.contains("</title>"))))) {
            if ((!p6.contains("item.title")) || (!p6.contains("+.msg"))) {
                return java.util.regex.Pattern.compile("\\s*|\t|\r|\n", 2).matcher(java.util.regex.Pattern.compile("<[^>]+>", 2).matcher(java.util.regex.Pattern.compile("<style[^>]*?>[\\s\\S]*?<\\/style>", 2).matcher(java.util.regex.Pattern.compile("<script[^>]*?>[\\s\\S]*?<\\/script>", 2).matcher(java.util.regex.Pattern.compile("<w[^>]*?>[\\s\\S]*?<\\/w[^>]*?>", 2).matcher(p6).replaceAll("")).replaceAll("")).replaceAll("")).replaceAll("")).replaceAll(String v3).replaceAll(" ", "").trim();
            } else {
                return p6.split("item.title")[1].split("\\+.msg")[0];
            }
        } else {
            return p6.split("<title>")[1].split("</title>")[0].replace("<![CDATA[", "").replace("]]>", "").replaceAll("&gt;", "");
        }
    }

    public static int getMatchContent(String p2)
    {
        if (!p2.contains("   a")) {
            if (!p2.contains("   b")) {
                if (!p2.contains("   c")) {
                    if (!p2.contains("   d")) {
                        if (!p2.contains("   e")) {
                            if (!p2.contains("   f")) {
                                if (!p2.contains("   g")) {
                                    if (!p2.contains("   h")) {
                                        if (!p2.contains("   i")) {
                                            if (!p2.contains("   j")) {
                                                if (!p2.contains("   k")) {
                                                    if (!p2.contains("   l")) {
                                                        if (!p2.contains("   m")) {
                                                            if (!p2.contains("   n")) {
                                                                if (!p2.contains("   o")) {
                                                                    if (!p2.contains("   p")) {
                                                                        if (!p2.contains("   q")) {
                                                                            if (!p2.contains("   r")) {
                                                                                if (!p2.contains("   s")) {
                                                                                    if (!p2.contains("   t")) {
                                                                                        if (!p2.contains("   u")) {
                                                                                            if (!p2.contains("   v")) {
                                                                                                if (!p2.contains("   w")) {
                                                                                                    if (!p2.contains("   x")) {
                                                                                                        if (!p2.contains("   y")) {
                                                                                                            if (!p2.contains("   z")) {
                                                                                                                if (!p2.contains("   A")) {
                                                                                                                    if (!p2.contains("   B")) {
                                                                                                                        if (!p2.contains("   C")) {
                                                                                                                            if (!p2.contains("   D")) {
                                                                                                                                if (!p2.contains("   E")) {
                                                                                                                                    if (!p2.contains("   F")) {
                                                                                                                                        if (!p2.contains("   G")) {
                                                                                                                                            if (!p2.contains("   H")) {
                                                                                                                                                if (!p2.contains("   I")) {
                                                                                                                                                    if (!p2.contains("   J")) {
                                                                                                                                                        if (!p2.contains("   K")) {
                                                                                                                                                            if (!p2.contains("   L")) {
                                                                                                                                                                if (!p2.contains("   M")) {
                                                                                                                                                                    if (!p2.contains("   N")) {
                                                                                                                                                                        if (!p2.contains("   O")) {
                                                                                                                                                                            if (!p2.contains("   P")) {
                                                                                                                                                                                if (!p2.contains("   Q")) {
                                                                                                                                                                                    if (!p2.contains("   R")) {
                                                                                                                                                                                        if (!p2.contains("   S")) {
                                                                                                                                                                                            if (!p2.contains("   T")) {
                                                                                                                                                                                                if (!p2.contains("   U")) {
                                                                                                                                                                                                    if (!p2.contains("   V")) {
                                                                                                                                                                                                        if (!p2.contains("   W")) {
                                                                                                                                                                                                            if (!p2.contains("   X")) {
                                                                                                                                                                                                                if (!p2.contains("   Y")) {
                                                                                                                                                                                                                    if (!p2.contains("   Z")) {
                                                                                                                                                                                                                        return 0;
                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                        return p2.indexOf("   Z");
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                    return p2.indexOf("   Y");
                                                                                                                                                                                                                }
                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                return p2.indexOf("   X");
                                                                                                                                                                                                            }
                                                                                                                                                                                                        } else {
                                                                                                                                                                                                            return p2.indexOf("   W");
                                                                                                                                                                                                        }
                                                                                                                                                                                                    } else {
                                                                                                                                                                                                        return p2.indexOf("   V");
                                                                                                                                                                                                    }
                                                                                                                                                                                                } else {
                                                                                                                                                                                                    return p2.indexOf("   U");
                                                                                                                                                                                                }
                                                                                                                                                                                            } else {
                                                                                                                                                                                                return p2.indexOf("   T");
                                                                                                                                                                                            }
                                                                                                                                                                                        } else {
                                                                                                                                                                                            return p2.indexOf("   S");
                                                                                                                                                                                        }
                                                                                                                                                                                    } else {
                                                                                                                                                                                        return p2.indexOf("   R");
                                                                                                                                                                                    }
                                                                                                                                                                                } else {
                                                                                                                                                                                    return p2.indexOf("   Q");
                                                                                                                                                                                }
                                                                                                                                                                            } else {
                                                                                                                                                                                return p2.indexOf("   P");
                                                                                                                                                                            }
                                                                                                                                                                        } else {
                                                                                                                                                                            return p2.indexOf("   O");
                                                                                                                                                                        }
                                                                                                                                                                    } else {
                                                                                                                                                                        return p2.indexOf("   N");
                                                                                                                                                                    }
                                                                                                                                                                } else {
                                                                                                                                                                    return p2.indexOf("   M");
                                                                                                                                                                }
                                                                                                                                                            } else {
                                                                                                                                                                return p2.indexOf("   L");
                                                                                                                                                            }
                                                                                                                                                        } else {
                                                                                                                                                            return p2.indexOf("   K");
                                                                                                                                                        }
                                                                                                                                                    } else {
                                                                                                                                                        return p2.indexOf("   J");
                                                                                                                                                    }
                                                                                                                                                } else {
                                                                                                                                                    return p2.indexOf("   I");
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                                return p2.indexOf("   H");
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            return p2.indexOf("   G");
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        return p2.indexOf("   F");
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    return p2.indexOf("   E");
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                return p2.indexOf("   D");
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            return p2.indexOf("   C");
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        return p2.indexOf("   B");
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    return p2.indexOf("   A");
                                                                                                                }
                                                                                                            } else {
                                                                                                                return p2.indexOf("   z");
                                                                                                            }
                                                                                                        } else {
                                                                                                            return p2.indexOf("   y");
                                                                                                        }
                                                                                                    } else {
                                                                                                        return p2.indexOf("   x");
                                                                                                    }
                                                                                                } else {
                                                                                                    return p2.indexOf("   w");
                                                                                                }
                                                                                            } else {
                                                                                                return p2.indexOf("   v");
                                                                                            }
                                                                                        } else {
                                                                                            return p2.indexOf("   u");
                                                                                        }
                                                                                    } else {
                                                                                        return p2.indexOf("   t");
                                                                                    }
                                                                                } else {
                                                                                    return p2.indexOf("   s");
                                                                                }
                                                                            } else {
                                                                                return p2.indexOf("   r");
                                                                            }
                                                                        } else {
                                                                            return p2.indexOf("   q");
                                                                        }
                                                                    } else {
                                                                        return p2.indexOf("   p");
                                                                    }
                                                                } else {
                                                                    return p2.indexOf("   o");
                                                                }
                                                            } else {
                                                                return p2.indexOf("   n");
                                                            }
                                                        } else {
                                                            return p2.indexOf("   m");
                                                        }
                                                    } else {
                                                        return p2.indexOf("   l");
                                                    }
                                                } else {
                                                    return p2.indexOf("   k");
                                                }
                                            } else {
                                                return p2.indexOf("   j");
                                            }
                                        } else {
                                            return p2.indexOf("   i");
                                        }
                                    } else {
                                        return p2.indexOf("   h");
                                    }
                                } else {
                                    return p2.indexOf("   g");
                                }
                            } else {
                                return p2.indexOf("   f");
                            }
                        } else {
                            return p2.indexOf("   e");
                        }
                    } else {
                        return p2.indexOf("   d");
                    }
                } else {
                    return p2.indexOf("   c");
                }
            } else {
                return p2.indexOf("   b");
            }
        } else {
            return p2.indexOf("   a");
        }
    }

    public static boolean isChineseChar(char p1)
    {
        return String.valueOf(p1).matches("[一-龥]");
    }

    public static boolean isMatchContent(String p2)
    {
        if (!android.text.TextUtils.isEmpty(p2)) {
            if (p2.contains("\"  ")) {
                if ((!p2.contains("   a")) && ((!p2.contains("   b")) && ((!p2.contains("   c")) && ((!p2.contains("   d")) && ((!p2.contains("   e")) && ((!p2.contains("   f")) && ((!p2.contains("   g")) && ((!p2.contains("   h")) && ((!p2.contains("   i")) && ((!p2.contains("   j")) && ((!p2.contains("   k")) && ((!p2.contains("   l")) && ((!p2.contains("   m")) && ((!p2.contains("   n")) && ((!p2.contains("   o")) && ((!p2.contains("   p")) && ((!p2.contains("   q")) && ((!p2.contains("   r")) && ((!p2.contains("   s")) && ((!p2.contains("   t")) && ((!p2.contains("   u")) && ((!p2.contains("   v")) && ((!p2.contains("   w")) && ((!p2.contains("   x")) && ((!p2.contains("   y")) && ((!p2.contains("   z")) && ((!p2.contains("   A")) && ((!p2.contains("   B")) && ((!p2.contains("   C")) && ((!p2.contains("   D")) && ((!p2.contains("   E")) && ((!p2.contains("   F")) && ((!p2.contains("   G")) && ((!p2.contains("   H")) && ((!p2.contains("   I")) && ((!p2.contains("   J")) && ((!p2.contains("   K")) && ((!p2.contains("   L")) && ((!p2.contains("   M")) && ((!p2.contains("   N")) && ((!p2.contains("   O")) && ((!p2.contains("   P")) && ((!p2.contains("   Q")) && ((!p2.contains("   R")) && ((!p2.contains("   S")) && ((!p2.contains("   T")) && ((!p2.contains("   U")) && ((!p2.contains("   V")) && ((!p2.contains("   W")) && ((!p2.contains("   X")) && ((!p2.contains("   Y")) && (!p2.contains("   Z"))))))))))))))))))))))))))))))))))))))))))))))))))))) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }
}
