package k0;

import android.drm.DrmManagerClient;
import android.os.SystemProperties;
import android.text.format.Time;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class ma extends nt {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static int f7873r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f7874s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f7875t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static int f7876u;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7878c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f7879d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 18}, new int[]{4, 26}, new int[]{5, 18}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 29}, new int[]{11, 3}, new int[]{12, 4}, new int[]{50, 1}, new int[]{128, 21}, new int[]{129, 5}, new int[]{130, 6}, new int[]{131, 54}, new int[]{132, 25}, new int[]{133, 3}, new int[]{134, 74}, new int[]{135, 25}, new int[]{136, 4}, new int[]{137, 75}, new int[]{138, 54}, new int[]{139, 18}, new int[]{140, 55}, new int[]{141, 38}, new int[]{142, -1}, new int[]{143, 1}, new int[]{144, 54}, new int[]{145, 5}, new int[]{146, 27}, new int[]{147, 28}, new int[]{148, 32}, new int[]{149, 33}, new int[]{150, 29}, new int[]{151, 12}, new int[]{152, 38}, new int[]{153, 16}, new int[]{i.a.Theme_actionModeShareDrawable, 32}, new int[]{i.a.Theme_actionModeFindDrawable, 33}, new int[]{i.a.Theme_actionModeWebSearchDrawable, 32}, new int[]{i.a.Theme_actionModePopupWindowStyle, 33}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[][] f7880e = {new int[]{1, 7}, new int[]{2, 8}, new int[]{5, 18}, new int[]{6, 12}, new int[]{7, 2}, new int[]{11, 3}, new int[]{12, 4}, new int[]{16, 9}, new int[]{17, 6}, new int[]{18, 54}, new int[]{19, 25}, new int[]{20, 3}, new int[]{21, 4}, new int[]{22, 74}, new int[]{23, 25}, new int[]{24, 75}, new int[]{25, 54}, new int[]{26, 18}, new int[]{27, 55}, new int[]{28, 38}, new int[]{29, 34}, new int[]{30, 35}, new int[]{31, 32}, new int[]{32, 33}, new int[]{33, 29}, new int[]{34, 30}, new int[]{35, 31}, new int[]{36, -1}, new int[]{37, 1}, new int[]{38, 16}, new int[]{50, 1}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7881f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f7882g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f7883h = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7884i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f7885j = new c();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f7886k = new d();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f7887l = new e();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public o1.g0 f7888m = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f7889n = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f7890o = 2;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f7891p = 3;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f7892q = 4;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ma.a3();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            byte b2 = (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN);
            byte b3 = (byte) (time.month + 1);
            byte b4 = (byte) time.monthDay;
            byte b5 = (byte) time.hour;
            byte b6 = (byte) time.minute;
            int i2 = pt.f9195c;
            if (i2 == 34 || i2 == 35) {
                z.k.s(227, 178, 3, b5 & 255, b6 & 255, time.second & 255);
            } else {
                z.k.s(227, 178, 6, (time.second << 2) & 255, (b6 << 2) & 255, (b5 << 3) & 255, (b4 << 3) & 255, (b3 << 4) & 255, (b2 << 2) & 255);
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(ma.this.f7886k);
            ma.this.f7884i = 5;
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ma maVar = ma.this;
            int i2 = maVar.f7884i - 1;
            maVar.f7884i = i2;
            if (i2 <= 0) {
                l0.b0.p0(maVar.f7886k);
                ma.this.f7884i = 5;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (pt.f9195c == 27 && u0.b.f17301a0 == 1) {
                ma maVar2 = ma.this;
                maVar2.d3(maVar2.f7888m.b(1, 0), ma.this.f7888m.b(2, 0), ma.this.f7888m.b(3, 0), ma.this.f7888m.b(4, 0));
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = pt.f9195c;
            if (i2 == 13) {
                z.k.s(227, -18, 2, 160, 0);
            }
            if (i2 == 32) {
                z.k.s(227, -18, 2, 160, 4);
                return;
            }
            switch (i2) {
                case 15:
                    z.k.s(227, -18, 2, 160, 2);
                    break;
                case 16:
                    z.k.s(227, -18, 2, 160, 1);
                    break;
                case 17:
                    z.k.s(227, -18, 2, 160, 3);
                    break;
                case 18:
                    z.k.s(227, -18, 2, 161, 1);
                    break;
                case 19:
                case 20:
                    z.k.s(227, -18, 2, 161, 2);
                    break;
                default:
                    switch (i2) {
                        case 26:
                            z.k.s(227, -18, 2, 161, 3);
                            break;
                        case 27:
                            z.k.s(227, -18, 2, 161, 4);
                            break;
                        case 28:
                        case 29:
                            z.k.s(227, -18, 2, 161, 5);
                            break;
                    }
                    break;
            }
        }
    }

    public static void a3() {
        int[] iArr = new int[37];
        iArr[0] = 227;
        iArr[1] = 154;
        iArr[2] = 34;
        int i2 = u0.b.D;
        if (i2 == 1) {
            int i3 = w0.d.f17793j;
            int i4 = w0.d.f17791h;
            if (i4 == 65536 || i4 == 65537 || i4 == 65538) {
                iArr[3] = 1;
                if (i3 >= 65536) {
                    i3 -= 65536;
                }
            } else {
                iArr[3] = 2;
            }
            iArr[4] = 1;
            int i5 = i3 % 6;
            if (i5 != 0 || i3 == 0) {
                iArr[5] = i5;
            } else {
                iArr[5] = 6;
            }
            int i6 = w0.d.f17792i;
            iArr[6] = (i6 >> 8) & 255;
            iArr[7] = i6 & 255;
        } else if (i2 == 2 || i2 == 3) {
            iArr[3] = 5;
        } else if (i2 == 8 || i2 == 10) {
            iArr[3] = 4;
            iArr[4] = 1;
            int i7 = u0.b.u3;
            iArr[5] = i7 & 255;
            iArr[6] = (i7 >> 8) & 255;
            int i8 = u0.b.v3;
            iArr[7] = i8 & 255;
            iArr[8] = (i8 >> 8) & 255;
        }
        z.k.s(iArr);
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void O2(int[] iArr) {
        if (iArr == null || iArr.length < 2) {
            return;
        }
        int i2 = iArr[0];
        a.f.p().t(LogType.CANBUS, "Air codeCmd = " + iArr[0] + "      value = " + iArr[1]);
        switch (pt.f9191a) {
            case 196922:
            case 1507642:
            case 1638714:
            case 2228538:
            case 2294074:
                if (i2 != 41) {
                    if (i2 != 42) {
                        if (i2 != 68) {
                            switch (i2) {
                                case 33:
                                    if (iArr[1] == 0) {
                                        if (pt.f9203g[21] != 0) {
                                            z.k.s(227, -125, 2, 168, 1);
                                        }
                                    } else if (pt.f9203g[21] == 0) {
                                        z.k.s(227, -125, 2, 160, 1);
                                    }
                                    break;
                                case 34:
                                    if (iArr[1] == 0) {
                                        if (pt.f9203g[11] == 1) {
                                            z.k.s(227, -125, 2, 164, 0);
                                        }
                                    } else if (pt.f9203g[11] == 0) {
                                        z.k.s(227, -125, 2, 164, 1);
                                    }
                                    break;
                                case 35:
                                    if (iArr[1] == 0) {
                                        if (pt.f9203g[13] == 1) {
                                            z.k.s(227, -125, 2, 169, 0);
                                        }
                                    } else if (pt.f9203g[13] == 0) {
                                        z.k.s(227, -125, 2, 169, 1);
                                    }
                                    break;
                                case 36:
                                    if (iArr[1] == 0) {
                                        if (pt.f9203g[65] == 1) {
                                            z.k.s(227, -125, 2, 163, 1);
                                        }
                                    } else if (pt.f9203g[65] == 0) {
                                        z.k.s(227, -125, 2, 163, 4);
                                    }
                                    break;
                                case 37:
                                    if (iArr[1] == 0) {
                                        if (pt.f9203g[16] == 1) {
                                            z.k.s(227, -125, 2, 167, 0);
                                        }
                                    } else if (pt.f9203g[16] == 0) {
                                        z.k.s(227, -125, 2, 167, 1);
                                    }
                                    break;
                                case 38:
                                    if (iArr[1] == 1) {
                                        if (pt.f9203g[12] == 0) {
                                            z.k.s(227, -125, 2, 165, 0);
                                        }
                                        break;
                                    } else if (iArr[1] == 0 && pt.f9203g[12] == 1) {
                                        z.k.s(227, -125, 2, 165, 1);
                                        break;
                                    }
                                    break;
                                case 39:
                                    if (iArr[1] != -1) {
                                        z.k.s(227, -125, 2, 160, 0);
                                    } else {
                                        z.k.s(227, -125, 2, 160, 1);
                                    }
                                    break;
                            }
                        } else {
                            if (iArr[1] == 1) {
                                z.k.s(227, -77, 2, 81, 0);
                            } else if (iArr[1] == 2) {
                                z.k.s(227, -77, 2, 81, 1);
                            } else if (iArr[1] == 3) {
                                z.k.s(227, -77, 2, 82, 0);
                            } else if (iArr[1] == 4) {
                                z.k.s(227, -77, 2, 82, 1);
                            } else if (iArr[1] == 5) {
                                z.k.s(227, -77, 2, 83, 0);
                            } else if (iArr[1] == 6) {
                                z.k.s(227, -77, 2, 83, 1);
                            } else if (iArr[1] == 7) {
                                z.k.s(227, -77, 2, 84, 0);
                            } else if (iArr[1] == 8) {
                                z.k.s(227, -77, 2, 84, 1);
                            } else if (iArr[1] == 9) {
                                z.k.s(227, -77, 2, 80, 0);
                            } else if (iArr[1] == 10) {
                                z.k.s(227, -77, 2, 80, 1);
                            } else if (iArr[1] == 11) {
                                z.k.s(227, -77, 2, 85, 0);
                            } else if (iArr[1] == 12) {
                                z.k.s(227, -77, 2, 85, 1);
                            } else if (iArr[1] == 13) {
                                z.k.s(227, -77, 2, 86, 0);
                            } else if (iArr[1] == 14) {
                                z.k.s(227, -77, 2, 86, 1);
                            } else if (iArr[1] == 15) {
                                z.k.s(227, -77, 2, 87, 0);
                            } else if (iArr[1] == 16) {
                                z.k.s(227, -77, 2, 87, 1);
                            }
                            break;
                        }
                    } else {
                        if (iArr[1] == 0) {
                            z.k.s(227, -125, 2, 161, 0);
                        } else {
                            z.k.s(227, -125, 2, 161, 1);
                        }
                        break;
                    }
                } else {
                    if (iArr[1] == 0) {
                        z.k.s(227, -125, 2, 161, 0);
                    } else {
                        z.k.s(227, -125, 2, 161, 1);
                    }
                    break;
                }
                break;
            default:
                if (i2 != 41) {
                    if (i2 != 42) {
                        if (i2 != 56) {
                            if (i2 != 67) {
                                if (i2 != 68) {
                                    switch (i2) {
                                        case 33:
                                            if (iArr[1] == 0) {
                                                if (pt.f9203g[10] == 1) {
                                                    z.k.s(227, -17, 3, 125, 64, 0);
                                                }
                                            } else if (pt.f9203g[10] == 0) {
                                                z.k.s(227, -17, 3, 125, 64, 1);
                                            }
                                            break;
                                        case 34:
                                            if (iArr[1] == 0) {
                                                if (pt.f9203g[11] == 1) {
                                                    z.k.s(227, -17, 3, 125, 65, 0);
                                                }
                                            } else if (pt.f9203g[11] == 0) {
                                                z.k.s(227, -17, 3, 125, 65, 1);
                                            }
                                            break;
                                        case 35:
                                            if (iArr[1] == 0) {
                                                if (pt.f9203g[13] == 1) {
                                                    z.k.s(227, -57, 6, 32, 0, 0, 0, 0, 0);
                                                    a.i.a0(100L);
                                                    z.k.s(227, -57, 6, 0, 0, 0, 0, 0, 0);
                                                }
                                            } else if (pt.f9203g[13] == 0) {
                                                z.k.s(227, -57, 6, 32, 0, 0, 0, 0, 0);
                                                a.i.a0(100L);
                                                z.k.s(227, -57, 6, 0, 0, 0, 0, 0, 0);
                                            }
                                            break;
                                        case 36:
                                            if (iArr[1] == 0) {
                                                if (pt.f9203g[65] == 1) {
                                                    z.k.s(227, -17, 3, 125, 71, 0);
                                                }
                                            } else if (pt.f9203g[65] == 0) {
                                                z.k.s(227, -17, 3, 125, 71, 1);
                                            }
                                            break;
                                        case 37:
                                            if (iArr[1] == 0) {
                                                if (pt.f9203g[16] == 1) {
                                                    z.k.s(227, -17, 3, 125, 72, 0);
                                                }
                                            } else if (pt.f9203g[16] == 0) {
                                                z.k.s(227, -17, 3, 125, 72, 1);
                                            }
                                            break;
                                        case 38:
                                            if (iArr[1] == 1) {
                                                if (pt.f9203g[12] == 0) {
                                                    z.k.s(227, -17, 3, 125, 66, 0);
                                                }
                                                break;
                                            } else if (iArr[1] == 0 && pt.f9203g[12] == 1) {
                                                z.k.s(227, -17, 3, 125, 66, 1);
                                                break;
                                            }
                                            break;
                                        case 39:
                                            if (iArr[1] != -1) {
                                                z.k.s(227, -17, 3, 125, 68, 129);
                                            } else {
                                                z.k.s(227, -17, 3, 125, 68, 128);
                                            }
                                            break;
                                    }
                                } else {
                                    if (iArr[1] == 1) {
                                        z.k.s(227, -17, 4, 125, 2, 2, 1);
                                    } else if (iArr[1] == 2) {
                                        z.k.s(227, -17, 4, 125, 2, 2, 11);
                                    } else if (iArr[1] == 3) {
                                        z.k.s(227, -17, 4, 125, 2, 0, 1);
                                    } else if (iArr[1] == 4) {
                                        z.k.s(227, -17, 4, 125, 2, 0, 11);
                                    } else if (iArr[1] == 5) {
                                        z.k.s(227, -17, 4, 125, 2, 3, 1);
                                    } else if (iArr[1] == 6) {
                                        z.k.s(227, -17, 4, 125, 2, 3, 11);
                                    } else if (iArr[1] == 7) {
                                        z.k.s(227, -17, 4, 125, 2, 1, 1);
                                    } else if (iArr[1] == 8) {
                                        z.k.s(227, -17, 4, 125, 2, 1, 11);
                                    } else if (iArr[1] == 9) {
                                        z.k.s(227, -17, 3, 125, 1, 0);
                                    } else if (iArr[1] == 10) {
                                        z.k.s(227, -17, 3, 125, 1, 1);
                                    } else if (iArr[1] == 11) {
                                        z.k.s(227, -17, 4, 125, 2, 16, 1);
                                    } else if (iArr[1] == 12) {
                                        z.k.s(227, -17, 4, 125, 2, 16, 11);
                                    }
                                    break;
                                }
                            } else {
                                int i3 = iArr[1];
                                if (i3 == 0) {
                                    z.k.s(227, 135, 1, 1);
                                    break;
                                } else if (i3 == 1) {
                                    z.k.s(227, 135, 1, 0);
                                    break;
                                } else if (i3 == 2) {
                                    z.k.s(227, 135, 1, 5);
                                    break;
                                } else if (i3 == 3) {
                                    z.k.s(227, 135, 1, 6);
                                    break;
                                } else if (i3 == 4) {
                                    z.k.s(227, 135, 1, 7);
                                    break;
                                } else if (i3 == 5) {
                                    z.k.s(227, 135, 1, 8);
                                    break;
                                }
                            }
                        } else {
                            if (iArr[1] < 17) {
                                z.k.s(227, -121, 2, 13, 0);
                            } else if (iArr[1] >= 17 && iArr[1] <= 31) {
                                z.k.s(227, -121, 2, 13, (iArr[1] - 16) * 2);
                            } else if (iArr[1] > 31) {
                                z.k.s(227, -121, 2, 13, 255);
                            }
                            break;
                        }
                    } else {
                        if (iArr[1] == 0) {
                            z.k.s(227, -17, 4, 125, 69, 1, 129);
                        } else {
                            z.k.s(227, -17, 4, 125, 69, 1, 128);
                        }
                        break;
                    }
                } else {
                    if (iArr[1] == 0) {
                        z.k.s(227, -17, 4, 125, 69, 0, 129);
                    } else {
                        z.k.s(227, -17, 4, 125, 69, 0, 128);
                    }
                    break;
                }
                break;
        }
    }

    @Override // k0.nt
    public void S2() {
        st.A(this.f7887l);
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        otVar.f8832i = 0;
        otVar.f8838o = 0;
        switch (pt.f9195c) {
            case 1:
            case 4:
            case 5:
                otVar.f8830g = 1;
                break;
            case 3:
            case 23:
            case 25:
                otVar.f8830g = 1;
                otVar.f8832i = 1;
                break;
            case 6:
            case 7:
            case 13:
            case 18:
            case 19:
            case 20:
                otVar.f8824a = new String[]{"com.syu.canbus"};
                otVar.f8830g = 1;
                otVar.f8832i = 1;
                break;
            case 8:
            case 28:
            case 29:
            case 34:
            case 35:
                otVar.f8824a = new String[]{"com.syu.canbus"};
                otVar.f8830g = 1;
                otVar.f8832i = 1;
                st.A(this.f7883h);
                break;
            case 11:
            case 27:
                otVar.f8824a = new String[]{"com.syu.canbus"};
                otVar.f8830g = 1;
                st.A(this.f7883h);
                break;
            case 32:
                otVar.f8824a = new String[]{"com.syu.canbus"};
                otVar.f8830g = 1;
                st.A(this.f7883h);
                w0.e.f17810a.a(this.f7882g, 1);
                w0.e.f17814e.a(this.f7882g, 1);
                u0.c.f17388t.a(this.f7882g, 1);
                u0.c.f17387s.a(this.f7882g, 1);
                u0.c.f17369a.a(this.f7882g, 1);
                break;
        }
        u0.c.f17381m.a(this.f7885j, 1);
        this.f8513a.f8836m = new int[]{33, 34, 35, 36, 37, 38, 39, 41, 42, 68};
    }

    /* JADX WARN: Unexpected iteration count in SwitchBreakVisitor. Please report as an issue */
    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int[][] iArr2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        byte b2 = bArr[i2];
        if (b2 == 33) {
            if (pt.a()) {
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                this.f7878c = b3 & 255;
                int i11 = pt.f9195c;
                if (i11 == 2 || i11 == 3 || i11 == 21 || i11 == 22 || i11 == 23 || i11 == 24 || i11 == 25 || i11 == 34 || i11 == 35) {
                    int i12 = 0;
                    while (true) {
                        iArr = this.f7880e;
                        if (i12 >= iArr.length) {
                            break;
                        }
                        int i13 = this.f7878c;
                        if (i13 == iArr[i12][0]) {
                            if (i13 == 0) {
                                break;
                            }
                            this.f7877b = i12;
                            break;
                        }
                        i12++;
                    }
                    switch (this.f7878c) {
                        case 34:
                            for (int i14 = 0; i14 < (b4 & 255); i14++) {
                                l0.b0.l0(30, 0);
                            }
                            l0.b0.l0(30, 1);
                            break;
                        case 35:
                            for (int i15 = 0; i15 < (b4 & 255); i15++) {
                                l0.b0.l0(31, 0);
                            }
                            l0.b0.l0(31, 1);
                            break;
                        case 36:
                            if ((b4 & 255) == 1) {
                                if (st.l0()) {
                                    if (o1.u.S("com.syu.fourcamera2")) {
                                        c.f.e().c(614);
                                    } else {
                                        c.f.e().c(590);
                                    }
                                } else if (u0.b.f17342o == 0) {
                                    st.a(1);
                                } else {
                                    st.a(0);
                                }
                            }
                            break;
                        default:
                            int i16 = b4 & 255;
                            if (i16 == 1) {
                                if (i12 < iArr.length) {
                                    l0.b0.l0(iArr[i12][1], 0);
                                }
                            } else if (i16 == 0) {
                                int i17 = this.f7877b;
                                if (i17 < iArr.length) {
                                    i4 = 255;
                                    if (i17 != 255) {
                                        l0.b0.l0(iArr[i17][1], 1);
                                    }
                                } else {
                                    i4 = 255;
                                }
                                this.f7877b = i4;
                            }
                            break;
                    }
                }
                int i18 = 0;
                while (true) {
                    iArr2 = this.f7879d;
                    if (i18 >= iArr2.length) {
                        break;
                    }
                    int i19 = this.f7878c;
                    if (i19 == iArr2[i18][0]) {
                        if (i19 == 0) {
                            break;
                        }
                        this.f7877b = i18;
                        break;
                    }
                    i18++;
                }
                int i20 = pt.f9195c;
                if (i20 == 6 || i20 == 7 || i20 == 19 || i20 == 20 || i20 == 28 || i20 == 29) {
                    int i21 = this.f7878c;
                    if (i21 == 5) {
                        if ((b4 & 255) == 1) {
                            int i22 = h0.c.E;
                            if (i22 == 3 || i22 == 4 || i22 == 5) {
                                l0.b0.l0(26, 0);
                                l0.b0.l0(26, 1);
                                return;
                            } else {
                                l0.b0.l0(13, 0);
                                l0.b0.l0(13, 1);
                                return;
                            }
                        }
                        return;
                    }
                    if (i21 == 142) {
                        if ((b4 & 255) == 1) {
                            if (u0.b.f17342o == 1) {
                                st.a(0);
                                z.k.s(227, -121, 1, 0);
                                return;
                            } else {
                                st.a(1);
                                z.k.s(227, -121, 1, 1);
                                return;
                            }
                        }
                        return;
                    }
                    switch (i21) {
                        case i.a.Theme_actionModeShareDrawable /* 241 */:
                            for (int i23 = 0; i23 < (b4 & 255); i23++) {
                                l0.b0.l0(8, 0);
                            }
                            l0.b0.l0(8, 1);
                            break;
                        case i.a.Theme_actionModeFindDrawable /* 242 */:
                            for (int i24 = 0; i24 < (b4 & 255); i24++) {
                                l0.b0.l0(7, 0);
                            }
                            l0.b0.l0(7, 1);
                            break;
                        case i.a.Theme_actionModeWebSearchDrawable /* 243 */:
                            for (int i25 = 0; i25 < (b4 & 255); i25++) {
                                l0.b0.l0(30, 0);
                            }
                            l0.b0.l0(30, 1);
                            break;
                        case i.a.Theme_actionModePopupWindowStyle /* 244 */:
                            for (int i26 = 0; i26 < (b4 & 255); i26++) {
                                l0.b0.l0(31, 0);
                            }
                            l0.b0.l0(31, 1);
                            break;
                        default:
                            int i27 = b4 & 255;
                            if (i27 == 1) {
                                if (i18 < iArr2.length) {
                                    l0.b0.l0(iArr2[i18][1], 0);
                                }
                            } else if (i27 == 0) {
                                int i28 = this.f7877b;
                                if (i28 < iArr2.length) {
                                    i5 = 255;
                                    if (i28 != 255) {
                                        l0.b0.l0(iArr2[i28][1], 1);
                                    }
                                } else {
                                    i5 = 255;
                                }
                                this.f7877b = i5;
                            }
                            break;
                    }
                }
                if (i20 != 11) {
                    int i29 = this.f7878c;
                    if (i29 == 142) {
                        if ((b4 & 255) == 1) {
                            if (u0.b.f17342o == 1) {
                                st.a(0);
                                z.k.s(227, -121, 1, 0);
                                return;
                            } else {
                                st.a(1);
                                z.k.s(227, -121, 1, 1);
                                return;
                            }
                        }
                        return;
                    }
                    switch (i29) {
                        case i.a.Theme_actionModeShareDrawable /* 241 */:
                            for (int i30 = 0; i30 < (b4 & 255); i30++) {
                                l0.b0.l0(8, 0);
                            }
                            l0.b0.l0(8, 1);
                            break;
                        case i.a.Theme_actionModeFindDrawable /* 242 */:
                            for (int i31 = 0; i31 < (b4 & 255); i31++) {
                                l0.b0.l0(7, 0);
                            }
                            l0.b0.l0(7, 1);
                            break;
                        case i.a.Theme_actionModeWebSearchDrawable /* 243 */:
                            for (int i32 = 0; i32 < (b4 & 255); i32++) {
                                l0.b0.l0(30, 0);
                            }
                            l0.b0.l0(30, 1);
                            break;
                        case i.a.Theme_actionModePopupWindowStyle /* 244 */:
                            for (int i33 = 0; i33 < (b4 & 255); i33++) {
                                l0.b0.l0(31, 0);
                            }
                            l0.b0.l0(31, 1);
                            break;
                        default:
                            int i34 = b4 & 255;
                            if (i34 == 1) {
                                if (i18 < iArr2.length) {
                                    l0.b0.l0(iArr2[i18][1], 0);
                                }
                            } else if (i34 == 0) {
                                int i35 = this.f7877b;
                                if (i35 < iArr2.length) {
                                    i6 = 255;
                                    if (i35 != 255) {
                                        l0.b0.l0(iArr2[i35][1], 1);
                                    }
                                } else {
                                    i6 = 255;
                                }
                                this.f7877b = i6;
                            }
                            break;
                    }
                }
                int i36 = this.f7878c;
                if (i36 == 11) {
                    if ((b4 & 255) == 1) {
                        int i37 = h0.c.E;
                        if (i37 == 3 || i37 == 4 || i37 == 5) {
                            l0.b0.l0(26, 0);
                            l0.b0.l0(26, 1);
                            return;
                        } else {
                            l0.b0.l0(68, 0);
                            l0.b0.l0(68, 1);
                            return;
                        }
                    }
                    return;
                }
                if (i36 == 12) {
                    if ((b4 & 255) == 1) {
                        if (h0.c.E != 4) {
                            l0.b0.l0(67, 0);
                            l0.b0.l0(67, 1);
                            return;
                        } else {
                            l0.b0.l0(18, 0);
                            l0.b0.l0(18, 1);
                            return;
                        }
                    }
                    return;
                }
                if (i36 == 142) {
                    if ((b4 & 255) == 1) {
                        if (u0.b.f17342o == 1) {
                            st.a(0);
                            z.k.s(227, -121, 1, 0);
                            return;
                        } else {
                            st.a(1);
                            z.k.s(227, -121, 1, 1);
                            return;
                        }
                    }
                    return;
                }
                switch (i36) {
                    case i.a.Theme_actionModeShareDrawable /* 241 */:
                        for (int i38 = 0; i38 < (b4 & 255); i38++) {
                            l0.b0.l0(8, 0);
                        }
                        l0.b0.l0(8, 1);
                        break;
                    case i.a.Theme_actionModeFindDrawable /* 242 */:
                        for (int i39 = 0; i39 < (b4 & 255); i39++) {
                            l0.b0.l0(7, 0);
                        }
                        l0.b0.l0(7, 1);
                        break;
                    case i.a.Theme_actionModeWebSearchDrawable /* 243 */:
                        for (int i40 = 0; i40 < (b4 & 255); i40++) {
                            l0.b0.l0(30, 0);
                        }
                        l0.b0.l0(30, 1);
                        break;
                    case i.a.Theme_actionModePopupWindowStyle /* 244 */:
                        for (int i41 = 0; i41 < (b4 & 255); i41++) {
                            l0.b0.l0(31, 0);
                        }
                        l0.b0.l0(31, 1);
                        break;
                    default:
                        int i42 = b4 & 255;
                        if (i42 == 1) {
                            if (i18 < iArr2.length) {
                                l0.b0.l0(iArr2[i18][1], 0);
                            }
                        } else if (i42 == 0) {
                            int i43 = this.f7877b;
                            if (i43 < iArr2.length) {
                                i7 = 255;
                                if (i43 != 255) {
                                    l0.b0.l0(iArr2[i43][1], 1);
                                }
                            } else {
                                i7 = 255;
                            }
                            this.f7877b = i7;
                        }
                        break;
                }
            }
            return;
        }
        if (b2 == 64) {
            int i44 = i2 + 2;
            st.z0(184, (bArr[i44] >> 7) & 1);
            st.z0(185, (bArr[i44] >> 6) & 1);
            st.z0(178, (bArr[i44] >> 5) & 1);
            st.z0(179, (bArr[i44] >> 4) & 1);
            st.z0(180, (bArr[i44] >> 0) & 15);
            int i45 = i2 + 3;
            st.z0(181, (bArr[i45] >> 6) & 1);
            st.z0(182, (bArr[i45] >> 4) & 3);
            st.z0(183, (bArr[i45] >> 0) & 15);
            int i46 = i2 + 4;
            st.z0(186, (bArr[i46] >> 6) & 1);
            st.z0(187, (bArr[i46] >> 5) & 1);
            st.z0(188, (bArr[i46] >> 4) & 1);
            st.z0(189, (bArr[i46] >> 2) & 3);
            st.z0(190, (bArr[i46] >> 1) & 1);
            st.z0(191, (bArr[i46] >> 0) & 1);
            int i47 = i2 + 5;
            st.z0(192, (bArr[i47] >> 7) & 1);
            st.z0(193, (bArr[i47] >> 6) & 1);
            st.z0(194, (bArr[i47] >> 5) & 1);
            st.z0(195, (bArr[i47] >> 4) & 1);
            st.z0(196, (bArr[i47] >> 0) & 15);
            st.z0(197, (bArr[i2 + 6] >> 0) & 255);
            st.z0(198, (bArr[i2 + 7] >> 0) & 255);
            int i48 = i2 + 8;
            st.z0(199, (bArr[i48] >> 3) & 1);
            st.z0(200, (bArr[i48] >> 1) & 1);
            st.z0(201, (bArr[i48] >> 0) & 3);
            st.z0(202, (bArr[i2 + 9] >> 0) & 255);
            return;
        }
        if (b2 == 66) {
            int i49 = i2 + 2;
            st.z0(125, (bArr[i49] >> 6) & 3);
            st.z0(126, (bArr[i49] >> 4) & 3);
            st.z0(127, (bArr[i49] >> 2) & 3);
            st.z0(128, (bArr[i49] >> 0) & 3);
            int i50 = i2 + 3;
            st.z0(129, (bArr[i50] >> 6) & 3);
            st.z0(130, (bArr[i50] >> 4) & 3);
            st.z0(131, (bArr[i50] >> 2) & 3);
            st.z0(132, (bArr[i50] >> 0) & 3);
            int i51 = i2 + 4;
            st.z0(133, (bArr[i51] >> 6) & 3);
            st.z0(134, (bArr[i51] >> 4) & 3);
            return;
        }
        if (b2 == 125) {
            int i52 = bArr[i2 + 2] & 255;
            if (i52 == 1) {
                if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                    int i53 = i2 + 3;
                    l0.c0.b((bArr[i53] >> 3) & 1, (bArr[i53] >> 4) & 1, 0);
                    return;
                } else {
                    int i54 = i2 + 3;
                    l0.c0.a((bArr[i54] >> 3) & 1, (bArr[i54] >> 4) & 1, 0);
                    return;
                }
            }
            if (i52 == 3) {
                int i55 = ((bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280)) / 100;
                st.z0(1031, i55);
                o1.x.C(pt.f9201f, 1049, new int[]{1, i55}, null, null);
                return;
            } else {
                if (i52 != 8) {
                    return;
                }
                st.i(bArr[i2 + 3], bArr[i2 + 4], true, 540);
                this.f7881f = true;
                return;
            }
        }
        if (b2 == 127) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 48) {
            byte b5 = bArr[i2 + 2];
            byte b6 = bArr[i2 + 3];
            int i56 = pt.f9195c;
            if (i56 == 18 || i56 == 19 || i56 == 20 || i56 == 21 || i56 == 22 || i56 == 23 || i56 == 24 || i56 == 25 || i56 == 26 || i56 == 27 || i56 == 28 || i56 == 29 || i56 == 34 || i56 == 35) {
                if (this.f7881f) {
                    return;
                }
                st.m(b6, b5, 7818, false, 5915);
                return;
            } else {
                if (this.f7881f) {
                    return;
                }
                st.m(b6, b5, 5480, false, 5480);
                return;
            }
        }
        if (b2 == 49) {
            st.z0(124, bArr[i2 + 2] & 255);
            return;
        }
        if (b2 == 54) {
            if (pt.a()) {
                l0.f0.i(bArr[i2 + 2]);
                return;
            }
            return;
        }
        if (b2 == 55) {
            int i57 = i2 + 2;
            st.z0(1001, bArr[i57]);
            if ((bArr[i57] & 255) != 0) {
                st.a(1);
                return;
            } else {
                st.a(0);
                return;
            }
        }
        switch (b2) {
            case 35:
                byte b7 = bArr[i2 + 2];
                byte b8 = bArr[i2 + 3];
                byte b9 = bArr[i2 + 4];
                byte b10 = bArr[i2 + 5];
                st.z0(10, (b7 >> 7) & 1);
                st.z0(11, (b7 >> 6) & 1);
                st.z0(12, (b7 >> 5) & 1);
                if (pt.f9195c == 8) {
                    st.z0(68, (b7 >> 4) & 1);
                }
                st.z0(13, (b7 >> 3) & 1);
                st.z0(38, (b7 >> 2) & 1);
                st.z0(16, (b7 >> 1) & 1);
                st.z0(65, b7 & 1);
                int i58 = 15 & b8;
                if (i58 != 1) {
                    if (i58 == 2) {
                        i8 = 0;
                        i10 = 1;
                    } else if (i58 == 3) {
                        i8 = 0;
                        i10 = 0;
                        i9 = 1;
                    } else if (i58 == 4) {
                        i10 = 0;
                        i8 = 1;
                        i9 = 1;
                    } else if (i58 != 5) {
                        i8 = 0;
                        i10 = 0;
                    } else {
                        i10 = 0;
                        i9 = 0;
                        i8 = 1;
                    }
                    i9 = i10;
                } else {
                    i8 = 0;
                    i9 = 0;
                    i10 = 1;
                }
                st.z0(18, i8);
                st.z0(19, i10);
                st.z0(20, i9);
                st.z0(21, b9 & 255);
                int i59 = b10 & 255;
                int i60 = pt.f9195c;
                if (i60 == 8 || i60 == 13 || i60 == 17 || i60 == 18 || i60 == 19 || i60 == 20 || i60 == 26 || i60 == 27 || i60 == 28 || i60 == 29 || i60 == 31) {
                    if (i59 < 124) {
                        st.z0(27, -2);
                    } else if (i59 > 156) {
                        st.z0(27, -3);
                    } else {
                        st.z0(27, i59);
                    }
                } else if (i59 <= 17) {
                    st.z0(27, -2);
                } else if (i59 >= 32) {
                    st.z0(27, -3);
                } else {
                    st.z0(27, i59);
                }
                st.z0(53, (bArr[i2 + 6] >> 3) & 1);
                break;
            case 36:
                if (pt.a()) {
                    byte b11 = bArr[i2 + 2];
                    byte b12 = bArr[i2 + 3];
                    int i61 = (b11 >> 4) & 15;
                    u0.d.R2(i61);
                    u0.d.S2(i61);
                    int i62 = (b12 >> 4) & 15;
                    u0.d.T2(i62);
                    u0.d.U2(i62);
                }
                break;
            case 37:
                if (pt.a()) {
                    u0.d.R2(bArr[i2 + 2] & 255);
                    u0.d.S2(bArr[i2 + 3] & 255);
                    u0.d.T2(bArr[i2 + 4] & 255);
                    u0.d.U2(bArr[i2 + 5] & 255);
                }
                break;
            case 38:
                int i63 = i2 + 2;
                int i64 = bArr[i63] & 255;
                int i65 = i2 + 3;
                int i66 = bArr[i65] & 255;
                int i67 = i2 + 4;
                int i68 = bArr[i67] & 255;
                int i69 = i2 + 5;
                int i70 = bArr[i69] & 255;
                if (i64 >= 10 && i66 >= 10 && i68 >= 10 && i70 >= 10) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i64 || l0.c0.f13058h != i66 || l0.c0.f13059i != i68 || l0.c0.f13060j != i70) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i64;
                l0.c0.f13058h = i66;
                l0.c0.f13059i = i68;
                l0.c0.f13060j = i70;
                u0.d.D2(bArr[i63] & 255);
                u0.d.E2(bArr[i65] & 255);
                u0.d.F2(bArr[i67] & 255);
                u0.d.G2(bArr[i69] & 255);
                break;
            case 39:
                int i71 = bArr[i2 + 2] & 255;
                int i72 = i2 + 3;
                int i73 = bArr[i72] & 255;
                int i74 = i2 + 4;
                int i75 = bArr[i74] & 255;
                if (i71 == 1) {
                    st.z0(103, i73);
                    st.z0(104, i75);
                } else if (i71 == 2) {
                    st.z0(105, (((bArr[i72] << 8) & 65280) | (bArr[i74] & 255)) & 65535);
                    st.z0(106, (((bArr[i2 + 5] << 8) & 65280) | (bArr[i2 + 6] & 255)) & 65535);
                    st.z0(107, bArr[i2 + 7] & 255);
                    st.z0(108, bArr[i2 + 8] & 255);
                    st.z0(109, bArr[i2 + 9] & 255);
                    st.z0(110, bArr[i2 + 10] & 255);
                    st.z0(111, bArr[i2 + 11] & 255);
                    st.z0(112, bArr[i2 + 12] & 255);
                    st.z0(113, bArr[i2 + 13] & 255);
                } else if (i71 == 3) {
                    st.z0(114, bArr[i72] & 255);
                    st.z0(115, bArr[i74] & 255);
                }
                break;
            case 40:
                byte b13 = bArr[i2 + 2];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (b13 >> 7) & 1);
                    st.z0(2, (b13 >> 6) & 1);
                } else {
                    st.z0(2, (b13 >> 7) & 1);
                    st.z0(1, (b13 >> 6) & 1);
                }
                st.z0(4, (b13 >> 5) & 1);
                st.z0(3, (b13 >> 4) & 1);
                st.z0(5, (b13 >> 3) & 1);
                st.z0(0, (b13 >> 2) & 1);
                break;
            case 41:
                int i76 = bArr[i2 + 2] & 255;
                int i77 = bArr[i2 + 3] & 255;
                if (i76 != 1) {
                    if (i76 != 2) {
                        if (i76 != 3) {
                            if (i76 != 4) {
                                if (i76 != 5) {
                                    if (i76 != 7) {
                                        if (i76 != 8) {
                                            if (i76 != 9) {
                                                if (i76 != 10) {
                                                    if (i76 != 11) {
                                                        if (i76 != 12) {
                                                            if (i76 != 13) {
                                                                if (i76 != 14) {
                                                                    if (i76 != 15) {
                                                                        if (i76 != 16) {
                                                                            if (i76 != 17) {
                                                                                if (i76 != 18) {
                                                                                    if (i76 != 19) {
                                                                                        if (i76 != 20) {
                                                                                            if (i76 != 32) {
                                                                                                if (i76 != 33) {
                                                                                                    if (i76 != 34) {
                                                                                                        if (i76 != 35) {
                                                                                                            if (i76 != 36) {
                                                                                                                if (i76 != 37) {
                                                                                                                    if (i76 == 38) {
                                                                                                                        st.z0(155, i77);
                                                                                                                    } else if (i76 == 39) {
                                                                                                                        st.z0(156, i77);
                                                                                                                    } else if (i76 == 40) {
                                                                                                                        st.z0(157, i77);
                                                                                                                    } else if (i76 == 41) {
                                                                                                                        st.z0(158, i77);
                                                                                                                    } else if (i76 == 42) {
                                                                                                                        st.z0(159, i77);
                                                                                                                    } else if (i76 == 43) {
                                                                                                                        st.z0(160, i77);
                                                                                                                    } else if (i76 == 44) {
                                                                                                                        st.z0(161, i77);
                                                                                                                    } else if (i76 == 45) {
                                                                                                                        st.z0(162, i77);
                                                                                                                    } else if (i76 == 46) {
                                                                                                                        st.z0(163, i77);
                                                                                                                    } else if (i76 == 47) {
                                                                                                                        st.z0(164, i77);
                                                                                                                    } else if (i76 == 48) {
                                                                                                                        st.z0(165, i77);
                                                                                                                    } else if (i76 == 49) {
                                                                                                                        st.z0(166, i77);
                                                                                                                    } else if (i76 == 50) {
                                                                                                                        st.z0(167, i77);
                                                                                                                    } else if (i76 == 51) {
                                                                                                                        st.z0(168, i77);
                                                                                                                    } else if (i76 == 52) {
                                                                                                                        st.z0(169, i77);
                                                                                                                    } else if (i76 == 53) {
                                                                                                                        st.z0(170, i77);
                                                                                                                    } else if (i76 == 54) {
                                                                                                                        st.z0(171, i77);
                                                                                                                    } else if (i76 == 55) {
                                                                                                                        st.z0(172, i77);
                                                                                                                    } else if (i76 == 56) {
                                                                                                                        st.z0(173, i77);
                                                                                                                    } else if (i76 == 57) {
                                                                                                                        st.z0(174, i77);
                                                                                                                    } else if (i76 == 58) {
                                                                                                                        st.z0(175, i77);
                                                                                                                    } else if (i76 == 59) {
                                                                                                                        st.z0(176, i77);
                                                                                                                    } else if (i76 == 60) {
                                                                                                                        st.z0(177, i77);
                                                                                                                    }
                                                                                                                    break;
                                                                                                                } else {
                                                                                                                    st.z0(154, i77);
                                                                                                                    break;
                                                                                                                }
                                                                                                            } else {
                                                                                                                st.z0(153, i77);
                                                                                                                break;
                                                                                                            }
                                                                                                        } else {
                                                                                                            st.z0(152, i77);
                                                                                                            break;
                                                                                                        }
                                                                                                    } else {
                                                                                                        st.z0(151, i77);
                                                                                                        break;
                                                                                                    }
                                                                                                } else {
                                                                                                    st.z0(150, i77);
                                                                                                    break;
                                                                                                }
                                                                                            } else {
                                                                                                st.z0(149, i77);
                                                                                                break;
                                                                                            }
                                                                                        } else {
                                                                                            st.z0(148, i77);
                                                                                            break;
                                                                                        }
                                                                                    } else {
                                                                                        st.z0(147, i77);
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    st.z0(146, i77);
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                st.z0(145, i77);
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            st.z0(144, i77);
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        st.z0(143, i77);
                                                                        break;
                                                                    }
                                                                } else {
                                                                    st.z0(142, i77);
                                                                    break;
                                                                }
                                                            } else {
                                                                st.z0(141, i77);
                                                                break;
                                                            }
                                                        } else {
                                                            st.z0(140, i77);
                                                            break;
                                                        }
                                                    } else {
                                                        st.z0(139, i77);
                                                        break;
                                                    }
                                                } else {
                                                    st.z0(123, i77);
                                                    break;
                                                }
                                            } else {
                                                st.z0(122, i77);
                                                break;
                                            }
                                        } else {
                                            st.z0(121, i77);
                                            break;
                                        }
                                    } else {
                                        st.z0(120, i77);
                                        break;
                                    }
                                } else {
                                    st.z0(119, i77);
                                    break;
                                }
                            } else {
                                st.z0(118, i77);
                                break;
                            }
                        } else {
                            st.z0(117, i77);
                            break;
                        }
                    } else {
                        st.z0(100, i77);
                        break;
                    }
                } else {
                    st.z0(99, i77);
                    break;
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        st.r0(this.f7887l);
        u0.c.f17381m.d(this.f7885j);
        l0.b0.p0(this.f7886k);
        st.r0(this.f7883h);
        w0.e.f17810a.d(this.f7882g);
        w0.e.f17814e.d(this.f7882g);
        u0.c.f17388t.d(this.f7882g);
        u0.c.f17387s.d(this.f7882g);
        u0.c.f17369a.d(this.f7882g);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 203) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            if (T2(iArr, 2)) {
                z.k.s(227, 131, 2, iArr[0], iArr[1]);
                return;
            }
            return;
        }
        if (i2 == 1) {
            if (T2(iArr, 6)) {
                z.k.s(227, 199, 6, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5]);
                return;
            }
            return;
        }
        if (i2 == 2) {
            if (T2(iArr, 2)) {
                z.k.s(227, 151, 2, iArr[0], iArr[1]);
                return;
            }
            return;
        }
        if (i2 == 3) {
            if (T2(iArr, 1)) {
                z.k.s(227, 144, 1, iArr[0]);
                return;
            }
            return;
        }
        if (i2 == 4) {
            d3(iArr[0], iArr[1], iArr[2], iArr[3]);
            return;
        }
        if (i2 == 5) {
            if (T2(iArr, 2)) {
                z.k.s(227, 179, 2, iArr[0], iArr[1]);
                return;
            }
            return;
        }
        if (i2 != 1003) {
            if (i2 == 1005 && iArr != null && iArr.length > 0) {
                z.k.s(227, -121, 1, iArr[0] + 5);
                return;
            }
            return;
        }
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        if (iArr[0] == 1) {
            z.k.s(227, -121, 1, 0);
            st.a(0);
        } else {
            z.k.s(227, -121, 1, 1);
            st.a(1);
        }
    }

    public final void d3(int i2, int i3, int i4, int i5) {
        f7873r = i2;
        f7874s = i3;
        f7875t = i4;
        f7876u = i5;
        st.z0(135, i2);
        st.z0(136, f7874s);
        st.z0(137, f7875t);
        st.z0(138, f7876u);
        z.k.s(227, 80, 4, f7873r, f7874s, f7875t, f7876u);
        int iB = this.f7888m.b(1, 0);
        int i6 = f7873r;
        if (iB != i6) {
            this.f7888m.g(1, i6);
        }
        int iB2 = this.f7888m.b(2, 0);
        int i7 = f7874s;
        if (iB2 != i7) {
            this.f7888m.g(2, i7);
        }
        int iB3 = this.f7888m.b(3, 0);
        int i8 = f7875t;
        if (iB3 != i8) {
            this.f7888m.g(3, i8);
        }
        int iB4 = this.f7888m.b(4, 0);
        int i9 = f7876u;
        if (iB4 != i9) {
            this.f7888m.g(4, i9);
        }
    }
}
