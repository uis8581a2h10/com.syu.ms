package k0;

import android.bluetooth.BluetoothClass;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.drm.DrmManagerClient;
import android.net.dhcp.DhcpPacket;
import android.opengl.GLES10;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class kc extends nt {
    public static int L = 255;
    public static int M = 255;
    public static int N = 255;
    public static Runnable O = new a();
    public static int P = 0;
    public static int Q = 0;
    public static int R = 0;
    public static int S = 0;
    public static int T = 0;
    public static int U = 0;
    public static int V = 0;
    public static int W = 0;
    public static int X = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7111e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7114h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7108b = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7112f = 255;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[][] f7113g = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 12}, new int[]{4, 13}, new int[]{5, 18}, new int[]{6, 26}, new int[]{8, 32}, new int[]{9, 33}, new int[]{12, 2}, new int[]{254, 5}, new int[]{i.a.Theme_dialogTitleDecorLayout, -1}, new int[]{129, 25}, new int[]{134, 6}, new int[]{137, 12}, new int[]{177, 25}, new int[]{178, 29}};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7115i = 255;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f7116j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7117k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7118l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[][] f7119m = {new int[]{1, 0}, new int[]{4, 55}, new int[]{6, 6}, new int[]{9, 12}, new int[]{16, 16}, new int[]{21, 34}, new int[]{22, 35}, new int[]{25, 3}, new int[]{26, 4}, new int[]{32, 1}, new int[]{36, 54}, new int[]{42, 29}, new int[]{43, 5}, new int[]{48, 18}, new int[]{51, 24}, new int[]{52, 18}, new int[]{53, 26}, new int[]{57, 25}, new int[]{59, 2}, new int[]{66, 38}, new int[]{75, 21}, new int[]{95, 13}};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f7120n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7121o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f7122p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public o1.g0 f7123q = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f7124r = 1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f7125s = 2;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f7126t = 3;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f7127u = 4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f7128v = 5;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f7129w = 6;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f7130x = 7;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f7131y = 8;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f7132z = 9;
    public Runnable A = new b();
    public byte B = 5;
    public Runnable C = new c();
    public Runnable D = new d();
    public float E = 0.0f;
    public int F = 255;
    public int G = 255;
    public Runnable H = new e();
    public Runnable I = new f();
    public int J = 0;
    public boolean K = false;

    public class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            kc.a3();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            kc kcVar = kc.this;
            int i2 = kcVar.f7121o;
            int i3 = u0.b.f17342o;
            if (i2 != i3) {
                kcVar.f7121o = i3;
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(kc.this.D);
            kc.this.B = (byte) 5;
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            kc kcVar = kc.this;
            byte b2 = (byte) (kcVar.B - 1);
            kcVar.B = b2;
            if (b2 <= 0) {
                l0.b0.p0(kcVar.D);
                kc.this.B = (byte) 5;
            }
            if (u0.b.f17301a0 == 1) {
                kcVar.j3(kcVar.f7123q.b(1, 0), kc.this.f7123q.b(2, 0), kc.this.f7123q.b(3, 0), kc.this.f7123q.b(4, 0), kc.this.f7123q.b(5, 0), 0, kc.this.f7123q.b(6, 0), kc.this.f7123q.b(7, 0), kc.this.f7123q.b(8, 0), kc.this.f7123q.b(9, 0));
                kc.this.K = false;
                switch (pt.f9195c) {
                    case 0:
                        z.k.s(227, 2, 36, 1, 0);
                        break;
                    case 1:
                        z.k.s(227, 2, 36, 2, 0);
                        break;
                    case 2:
                        z.k.s(227, 2, 36, 3, 0);
                        break;
                    case 3:
                        z.k.s(227, 2, 36, 4, 0);
                        break;
                    case 4:
                        z.k.s(227, 2, 36, 5, 0);
                        break;
                    case 5:
                        z.k.s(227, 2, 36, 5, 0);
                        break;
                    case 6:
                        z.k.s(227, 2, 36, 4, 0);
                        break;
                    case 7:
                        z.k.s(227, 2, 36, 4, 0);
                        break;
                    case 8:
                        z.k.s(227, 2, 36, 7, 0);
                        break;
                    case 9:
                        z.k.s(227, 2, 36, 6, 0);
                        break;
                    case 10:
                        z.k.s(227, 2, 36, 16, 0);
                        break;
                    case 11:
                        z.k.s(227, 2, 36, 17, 0);
                        break;
                    case 12:
                        z.k.s(227, 2, 36, 18, 0);
                        break;
                    case 13:
                        z.k.s(227, 2, 36, 129, 0);
                        break;
                    case 14:
                        z.k.s(227, 2, 36, 130, 0);
                        break;
                    case 15:
                        z.k.s(227, 2, 36, 161, 0);
                        break;
                    case 16:
                        z.k.s(227, 2, 36, 162, 0);
                        break;
                    case 18:
                        z.k.s(227, 2, 36, 164, 0);
                        break;
                    case 19:
                        z.k.s(227, 2, 36, 163, 0);
                        break;
                    case 20:
                        z.k.s(227, 2, 36, 8, 0);
                        break;
                    case 21:
                        z.k.s(227, 2, 36, 14, 0);
                        break;
                    case 22:
                        z.k.s(227, 2, 36, 15, 0);
                        break;
                    case 23:
                        z.k.s(227, 2, 36, 131, 0);
                        break;
                    case 24:
                        z.k.s(227, 2, 36, 132, 0);
                        break;
                    case 25:
                        z.k.s(227, 2, 36, 145, 0);
                        break;
                    case 26:
                        z.k.s(227, 2, 36, 146, 0);
                        break;
                    case 27:
                        z.k.s(227, 2, 36, 148, 0);
                        break;
                    case 28:
                        z.k.s(227, 2, 36, 147, 0);
                        break;
                    case 29:
                        z.k.s(227, 2, 36, 133, 0);
                        break;
                    case 30:
                        z.k.s(227, 2, 36, 149, 0);
                        break;
                    case 31:
                        z.k.s(227, 2, 36, 165, 0);
                        break;
                }
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            kc.this.E = u0.b.f17354s0;
            if (kc.this.E > 360.0f) {
                kc.p3(kc.this, 360.0f);
            }
            if (kc.this.E < 0.0f) {
                kc.p3(kc.this, 360.0f);
                kc kcVar = kc.this;
                kcVar.E = 360.0f - Math.abs(kcVar.E);
            }
            if ((kc.this.E <= 22.5d && kc.this.E >= 0.0f) || (kc.this.E >= 337.5d && kc.this.E <= 360.0f)) {
                kc.this.G = 0;
            } else if (kc.this.E > 22.5d && kc.this.E < 67.5d) {
                kc.this.G = 1;
            } else if (kc.this.E >= 67.5d && kc.this.E <= 112.5d) {
                kc.this.G = 2;
            } else if (kc.this.E > 112.5d && kc.this.E < 157.5d) {
                kc.this.G = 3;
            } else if (kc.this.E >= 157.5d && kc.this.E <= 202.5d) {
                kc.this.G = 4;
            } else if (kc.this.E > 202.5d && kc.this.E < 247.5d) {
                kc.this.G = 5;
            } else if (kc.this.E >= 247.5d && kc.this.E <= 292.5d) {
                kc.this.G = 6;
            } else if (kc.this.E <= 292.5d || kc.this.E >= 337.5d) {
                kc.this.G = 15;
            } else {
                kc.this.G = 7;
            }
            if (kc.this.G != kc.this.F) {
                z.k.s(227, 2, 157, 1, kc.this.G);
                kc kcVar2 = kc.this;
                kcVar2.F = kcVar2.G;
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            boolean zIs24HourFormat = DateFormat.is24HourFormat(App.c());
            z.k.s(227, 10, -53, 0, (byte) time.hour, (byte) time.minute, 0, 0, zIs24HourFormat ? 1 : 0, (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN), (byte) (time.month + 1), (byte) time.monthDay, 2);
        }
    }

    public static void a3() {
        int[] iArr = new int[39];
        for (int i2 = 0; i2 < 39; i2++) {
            iArr[i2] = 0;
        }
        iArr[0] = 37;
        iArr[1] = 149;
        iArr[2] = b3();
        if (u0.b.f17315f == 1) {
            iArr[2] = b3();
            int i3 = u0.b.D;
            if (i3 == 1) {
                int i4 = w0.d.f17791h;
                if (i4 - 65536 == 0) {
                    iArr[4] = 70;
                    iArr[6] = 77;
                    iArr[8] = 49;
                } else if (1 == i4 - 65536) {
                    iArr[4] = 70;
                    iArr[6] = 77;
                    iArr[8] = 50;
                } else if (2 == i4 - 65536) {
                    iArr[4] = 70;
                    iArr[6] = 77;
                    iArr[8] = 51;
                } else if (i4 + 0 == 0) {
                    iArr[4] = 65;
                    iArr[6] = 77;
                    iArr[8] = 49;
                } else if (1 == i4 + 0) {
                    iArr[4] = 65;
                    iArr[6] = 77;
                    iArr[8] = 50;
                }
                iArr[10] = 32;
                if (i4 - 65536 == 0 || 1 == i4 - 65536 || 2 == i4 - 65536) {
                    int i5 = w0.d.f17792i;
                    if (i5 / 10000 == 0) {
                        iArr[12] = 32;
                    } else {
                        iArr[12] = (i5 / 10000) + 48;
                    }
                    iArr[14] = ((i5 / 1000) % 10) + 48;
                    iArr[16] = ((i5 / 100) % 10) + 48;
                    iArr[18] = 46;
                    iArr[20] = ((i5 / 10) % 10) + 48;
                    iArr[22] = (i5 % 10) + 48;
                    iArr[24] = 77;
                    iArr[26] = 104;
                    iArr[28] = 122;
                } else {
                    int i6 = w0.d.f17792i;
                    if ((i6 / 1000) % 10 == 0) {
                        iArr[12] = 32;
                    } else {
                        iArr[12] = ((i6 / 1000) % 10) + 48;
                    }
                    iArr[14] = ((i6 / 100) % 10) + 48;
                    iArr[16] = ((i6 / 10) % 10) + 48;
                    iArr[18] = (i6 % 10) + 48;
                    iArr[20] = 75;
                    iArr[22] = 104;
                    iArr[24] = 122;
                }
            } else if (i3 == 2 || i3 == 3) {
                iArr[4] = 66;
                iArr[6] = 32;
                iArr[8] = 84;
            } else if (i3 == 4) {
                int i7 = o0.e.H;
                if (i7 == 1) {
                    iArr[4] = 68;
                    iArr[6] = 86;
                    iArr[8] = 68;
                } else if (i7 == 2) {
                    iArr[4] = 83;
                    iArr[6] = 68;
                    iArr[8] = 32;
                } else if (i7 == 3) {
                    iArr[4] = 85;
                    iArr[6] = 83;
                    iArr[8] = 66;
                }
                iArr[10] = 32;
                int i8 = o0.e.f16789r;
                iArr[12] = ((i8 / 60) / 100) + 48;
                iArr[14] = (((i8 / 60) / 10) % 10) + 48;
                iArr[16] = ((i8 / 60) % 10) + 48;
                iArr[18] = 58;
                iArr[20] = ((i8 % 60) / 100) + 48;
                iArr[22] = (((i8 % 60) / 10) % 10) + 48;
                iArr[24] = ((i8 % 60) % 10) + 48;
            } else if (i3 == 5) {
                iArr[4] = 65;
                iArr[6] = 85;
                iArr[8] = 88;
            } else if (i3 == 8) {
                iArr[4] = 77;
                iArr[6] = 80;
                iArr[8] = 51;
                iArr[10] = 32;
                iArr[12] = 32;
                int i9 = u0.b.w3;
                iArr[14] = ((i9 / 60) / 10) + 48;
                iArr[16] = ((i9 / 60) % 10) + 48;
                iArr[18] = 58;
                iArr[20] = ((i9 % 60) / 10) + 48;
                iArr[22] = ((i9 % 60) % 10) + 48;
                iArr[24] = 32;
            } else if (i3 == 9) {
                iArr[4] = 77;
                iArr[6] = 80;
                iArr[8] = 52;
                iArr[10] = 32;
                iArr[12] = 32;
                int i10 = u0.b.w3;
                iArr[14] = ((i10 / 60) / 10) + 48;
                iArr[16] = ((i10 / 60) % 10) + 48;
                iArr[18] = 58;
                iArr[20] = ((i10 % 60) / 10) + 48;
                iArr[22] = ((i10 % 60) % 10) + 48;
                iArr[24] = 32;
            } else if (i3 == 13) {
                iArr[4] = 68;
                iArr[6] = 86;
                iArr[8] = 68;
            }
        } else {
            iArr[2] = b3();
            iArr[4] = 65;
            iArr[6] = 117;
            iArr[8] = 100;
            iArr[10] = 105;
            iArr[12] = 111;
            iArr[14] = 32;
            iArr[16] = 79;
            iArr[18] = 102;
            iArr[20] = 102;
        }
        int[] iArr2 = new int[40];
        int i11 = 0;
        iArr2[0] = 227;
        while (i11 < 39) {
            int i12 = i11 + 1;
            iArr2[i12] = (byte) iArr[i11];
            i11 = i12;
        }
        z.k.s(iArr2);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0030  */
    public static int b3() {
        int i2 = 6;
        switch (u0.b.D) {
            case 0:
            case 5:
                i2 = 12;
                break;
            case 1:
                int i3 = w0.d.f17791h;
                if (i3 - 65536 <= 2) {
                    i2 = 1;
                } else if (i3 - 0 > 1) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                break;
            case 2:
            case 15:
                i2 = 10;
                break;
            case 4:
                int i4 = o0.e.H;
                if (i4 != 1) {
                    if (i4 == 2) {
                        i2 = 14;
                        break;
                    } else if (i4 != 3) {
                        i2 = 0;
                        break;
                    }
                }
            case 3:
            case 8:
            case 9:
            case 10:
                i2 = 13;
                break;
            case 6:
            case 7:
            case 11:
            case 12:
            case 14:
            default:
                i2 = 255;
                break;
            case 13:
                break;
        }
        if (u0.b.f17315f == 0) {
            return 0;
        }
        return i2;
    }

    public static int c3(int i2) {
        if (i2 == 0) {
            return 15;
        }
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 3;
        }
        if (i2 != 3) {
            return i2 != 4 ? 15 : 9;
        }
        return 6;
    }

    public static int e3(int i2) {
        if (i2 != 1) {
            if (i2 == 2) {
                return 3;
            }
            if (i2 == 3) {
                return 6;
            }
            if (i2 == 4) {
                return 9;
            }
            if (i2 == 255) {
                return 255;
            }
        }
        return 0;
    }

    public static int f3(int i2) {
        if (i2 != 1) {
            if (i2 == 2) {
                return 5;
            }
            if (i2 == 255) {
                return 255;
            }
        }
        return 0;
    }

    public static int g3(int i2) {
        if (i2 == 255) {
            return 255;
        }
        switch (i2) {
            case 1:
            default:
                return 0;
            case 2:
                return 2;
            case 3:
                return 4;
            case 4:
                return 6;
            case 5:
                return 8;
            case 6:
                return 9;
        }
    }

    public static void h3(int i2) {
        u0.d.B3((L == 2 || SystemProperties.getInt("persist.fyt.temperature", 0) == 1) ? (((i2 * 9) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR) | 268435456) & (-1) : (i2 * 5) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
    }

    public static void i3(int i2, int i3) {
        z.k.s(227, 3, 175, i2, 0, 0);
    }

    public static /* synthetic */ float p3(kc kcVar, float f2) {
        float f3 = kcVar.E % f2;
        kcVar.E = f3;
        return f3;
    }

    @Override // k0.nt
    public int[] K2() {
        return new int[]{8, 8};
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
        switch (iArr[0]) {
            case 33:
                if (iArr[1] == 0) {
                    if (pt.f9203g[10] == 1) {
                        d3(1);
                    }
                } else if (pt.f9203g[10] == 0) {
                    d3(1);
                }
                break;
            case 34:
                if (iArr[1] == 0) {
                    if (pt.f9203g[11] == 1) {
                        d3(2);
                    }
                } else if (pt.f9203g[11] == 0) {
                    d3(2);
                }
                break;
            case 35:
                if (iArr[1] == 0) {
                    if (pt.f9203g[13] == 1) {
                        d3(4);
                    }
                } else if (pt.f9203g[13] == 0) {
                    d3(4);
                }
                break;
            case 36:
                if (iArr[1] == 0) {
                    if (pt.f9203g[65] == 1) {
                        d3(5);
                    }
                } else if (pt.f9203g[65] == 0) {
                    d3(5);
                }
                break;
            case 37:
                if (iArr[1] == 0) {
                    if (pt.f9203g[16] == 1) {
                        d3(6);
                    }
                } else if (pt.f9203g[16] == 0) {
                    d3(6);
                }
                break;
            case 38:
                if (iArr[1] == 1) {
                    if (pt.f9203g[12] == 0) {
                        d3(7);
                    }
                    break;
                } else if (iArr[1] == 0 && pt.f9203g[12] == 1) {
                    d3(7);
                    break;
                }
                break;
            case 39:
                if (iArr[1] != -1) {
                    d3(12);
                } else {
                    d3(11);
                }
                break;
            case 41:
                if (iArr[1] == 0) {
                    d3(14);
                } else {
                    d3(13);
                }
                break;
            case 42:
                if (iArr[1] == 0) {
                    d3(16);
                } else {
                    d3(15);
                }
                break;
        }
    }

    @Override // k0.nt
    public void S2() {
        this.f7123q.a();
        o1.h.f16860a.a(this.H, 1);
        u0.c.f17381m.a(this.C, 1);
        st.A(this.I);
        st.A(O);
        w0.e.f17810a.a(O, 1);
        w0.e.f17814e.a(O, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8832i = 0;
        otVar.f8830g = 0;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
        otVar.f8835l = 0;
        otVar.f8838o = 1;
        int i2 = pt.f9195c;
        if (i2 != 3) {
            if (i2 == 17) {
                u0.c.f17374f.a(this.A, 1);
                ot otVar2 = this.f8513a;
                otVar2.f8829f = 1;
                otVar2.f8830g = 1;
                otVar2.f8832i = 1;
            } else if (i2 == 22 || i2 == 11) {
                otVar.f8835l = 1;
                otVar.f8829f = 1;
                otVar.f8830g = 1;
                otVar.f8832i = 1;
            } else if (i2 != 12) {
                otVar.f8829f = 1;
                otVar.f8830g = 1;
                otVar.f8832i = 1;
            }
        }
        this.f8513a.f8836m = new int[]{33, 34, 35, 36, 37, 38, 39, 41, 42};
        if (App.c().getResources().getConfiguration().orientation == 1) {
            this.f8513a.f8832i = 0;
            if (a.f.w() == 1080) {
                this.f8513a.f8832i = 1;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0dbc  */
    /* JADX WARN: Code duplicated, block: B:103:0x0dcc  */
    /* JADX WARN: Code duplicated, block: B:71:0x0d04  */
    /* JADX WARN: Code duplicated, block: B:74:0x0d12 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0d14  */
    /* JADX WARN: Code duplicated, block: B:76:0x0d20  */
    /* JADX WARN: Code duplicated, block: B:77:0x0d2b  */
    /* JADX WARN: Code duplicated, block: B:80:0x0d3c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0d3e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0d4a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0d55  */
    /* JADX WARN: Code duplicated, block: B:86:0x0d68  */
    /* JADX WARN: Code duplicated, block: B:88:0x0d6b  */
    /* JADX WARN: Code duplicated, block: B:90:0x0d6e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0d71  */
    /* JADX WARN: Code duplicated, block: B:93:0x0d73  */
    /* JADX WARN: Code duplicated, block: B:94:0x0d76  */
    /* JADX WARN: Code duplicated, block: B:97:0x0da3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x0da5  */
    /* JADX WARN: Code duplicated, block: B:99:0x0db1  */
    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int[][] iArr2;
        int i4;
        int[][] iArr3;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        switch (bArr[i2 + 1]) {
            case PackageManager.INSTALL_PARSE_FAILED_NOT_APK /* -100 */:
                st.z0(134, (bArr[i2 + 3] >> 0) & 255);
                break;
            case -91:
                byte b2 = 255;
                int i21 = bArr[i2 + 2] & 255;
                int i22 = ((bArr[i2 + 3] & 65280) | (bArr[i2 + 4] & 255)) & 255;
                StringBuilder sb = new StringBuilder();
                int i23 = i2 + 5;
                int i24 = (i2 + i3) - 3;
                while (i23 < i24) {
                    sb.append((char) (((bArr[i23] & b2) << 8) | (bArr[i23 + 1] & b2)));
                    i23 += 2;
                    b2 = 255;
                }
                st.A0(144, new int[]{i21, i22}, sb.toString());
                break;
            case -90:
                byte b3 = bArr[i2 + 8];
                st.z0(190, bArr[i2 + 2] & 255);
                st.z0(191, bArr[i2 + 3]);
                st.z0(192, bArr[i2 + 4]);
                st.z0(193, bArr[i2 + 5]);
                st.z0(194, bArr[i2 + 6]);
                st.z0(195, bArr[i2 + 7]);
                st.z0(132, (b3 >> 1) & 3);
                st.z0(133, (b3 >> 0) & 1);
                break;
            case -82:
                byte b4 = bArr[i2 + 2];
                byte b5 = bArr[i2 + 3];
                byte b6 = bArr[i2 + 4];
                byte b7 = bArr[i2 + 5];
                byte b8 = bArr[i2 + 6];
                byte b9 = bArr[i2 + 7];
                byte b10 = bArr[i2 + 8];
                byte b11 = bArr[i2 + 9];
                byte b12 = bArr[i2 + 10];
                byte b13 = bArr[i2 + 11];
                byte b14 = bArr[i2 + 12];
                byte b15 = bArr[i2 + 13];
                byte b16 = bArr[i2 + 14];
                st.z0(149, b4 & 1);
                int i25 = b6 & 1;
                st.z0(150, i25);
                st.z0(151, i25);
                st.z0(146, b7 & 255);
                st.z0(145, (b8 >> 1) & 1);
                st.z0(152, b8 & 1);
                st.z0(147, (((((b11 & 255) << 8) | (b12 & 255)) & 65535) << 16) | ((((b9 & 255) << 8) | (b10 & 255)) & 65535));
                st.z0(148, ((b13 << 8) & 65280) | (b14 & 255));
                st.z0(153, (b16 & 255) | ((b15 << 8) & 65280));
                break;
            case -63:
                byte b17 = bArr[i2 + 2];
                byte b18 = bArr[i2 + 3];
                byte b19 = bArr[i2 + 4];
                byte b20 = bArr[i2 + 5];
                st.z0(217, (b17 >> 6) & 3);
                st.z0(164, (b17 >> 4) & 3);
                st.z0(141, b17 & DhcpPacket.DHCP_DOMAIN_NAME);
                int i26 = b18 & 255;
                st.z0(37, i26);
                st.z0(161, b19 & 255);
                st.z0(131, b20 & 255);
                if (pt.a()) {
                    if (i26 == 1) {
                        L = 1;
                    } else if (i26 == 2) {
                        L = 2;
                    }
                    h3(this.f7108b);
                }
                break;
            case PackageManager.INSTALL_FAILED_UID_CHANGED /* -24 */:
                if (pt.f9195c == 17) {
                    if ((bArr[i2 + 5] & 255) != 0) {
                        st.a(1);
                    } else {
                        st.a(0);
                    }
                }
                break;
            case -16:
                st.M(new String(bArr, i2 + 2, i3 - 2));
                break;
            case 17:
                a.f.p().t(LogType.CANBUS, " DataCustomer.sCustomerId  =====   " + n0.k4.f16508b);
                if (15 == n0.k4.f16508b || 17 == pt.f9195c) {
                    int i27 = i2 + 2;
                    if (this.f7120n != ((bArr[i27] >> 7) & 1)) {
                        int i28 = (bArr[i27] >> 7) & 1;
                        this.f7120n = i28;
                        if (u0.b.f17342o == 0) {
                            if (i28 != 0) {
                                if (!o1.u.T(a.b.O)) {
                                    if (o1.u.S("com.syu.fourcamera2")) {
                                        this.f7122p = true;
                                        c.f.e().c(614);
                                    }
                                    st.t();
                                }
                            } else if (o1.u.T(a.b.O)) {
                                st.f();
                                if (this.f7122p && !o1.u.S("com.syu.fourcamera2")) {
                                    c.f.e().c(591);
                                }
                                this.f7122p = false;
                            }
                        }
                    }
                }
                if (pt.a()) {
                    byte b21 = bArr[i2 + 4];
                    byte b22 = bArr[i2 + 5];
                    this.f7110d = b21 & 255;
                    int i29 = 0;
                    while (true) {
                        iArr = this.f7113g;
                        if (i29 < iArr.length) {
                            int i30 = this.f7110d;
                            if (i30 != iArr[i29][0]) {
                                i29++;
                            } else if (i30 != 0) {
                                this.f7109c = i29;
                            }
                        }
                    }
                    int i31 = this.f7110d;
                    if (i31 != 8) {
                        if (i31 != 9) {
                            if (i31 != 24) {
                                if (i31 != 253) {
                                    int i32 = b22 & 255;
                                    if (i32 == 1) {
                                        if (i29 < iArr.length) {
                                            l0.b0.l0(iArr[i29][1], 0);
                                        }
                                    } else if (i32 == 0) {
                                        int i33 = this.f7109c;
                                        if (i33 < iArr.length && i33 != 255) {
                                            l0.b0.l0(iArr[i33][1], 1);
                                        }
                                        this.f7109c = 255;
                                    }
                                } else if ((b22 & 255) == 1) {
                                    if (u0.b.f17342o == 0) {
                                        st.a(1);
                                    } else {
                                        st.a(0);
                                    }
                                }
                            } else if ((b22 & 255) == 1) {
                                if (o1.u.S(a.b.Q)) {
                                    l0.b0.l0(6, 0);
                                    l0.b0.l0(6, 1);
                                } else {
                                    o1.u.f(a.b.R);
                                }
                            }
                        } else if ((b22 & 255) == 1) {
                            if (u0.b.D == 13) {
                                i3(4, 1);
                            } else {
                                l0.b0.l0(4, 0);
                                l0.b0.l0(4, 1);
                            }
                        }
                    } else if ((b22 & 255) == 1) {
                        if (u0.b.D == 13) {
                            i3(3, 1);
                        } else {
                            l0.b0.l0(3, 0);
                            l0.b0.l0(3, 1);
                        }
                    }
                    st.i(bArr[i2 + 9] & 255, bArr[i2 + 8] & 255, true, 540);
                }
                break;
            case 18:
                byte b23 = bArr[i2 + 4];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (b23 >> 6) & 1);
                    st.z0(2, (b23 >> 7) & 1);
                } else {
                    st.z0(1, (b23 >> 7) & 1);
                    st.z0(2, (b23 >> 6) & 1);
                }
                st.z0(3, (b23 >> 5) & 1);
                st.z0(4, (b23 >> 4) & 1);
                st.z0(5, (b23 >> 3) & 1);
                st.z0(0, (b23 >> 2) & 1);
                break;
            case 24:
                if (pt.f9195c == 17) {
                    int i34 = i2 + 3;
                    o1.x.C(pt.f9201f, 1049, new int[]{11, (8 & (((bArr[i34] >> 7) & 1) << 3)) | ((((bArr[i34] >> 6) & 1) << 4) & 16) | ((u0.b.f17361w << 6) & 64)}, null, null);
                    l0.c0.N1((bArr[i34] >> 7) & 1, (bArr[i34] >> 6) & 1, (bArr[i34] >> 3) & 1);
                }
                break;
            case 31:
                st.z0(249, (bArr[i2 + 2] >> 7) & 1);
                st.z0(250, bArr[i2 + 4] & 255);
                st.z0(251, bArr[i2 + 5] & 255);
                st.z0(252, bArr[i2 + 6] & 255);
                st.z0(i.a.Theme_dialogTitleDecorLayout, bArr[i2 + 7] & 255);
                break;
            case 33:
                if (SystemProperties.getInt("persist.fyt.hiworldbuttontype", 0) == 1) {
                    this.f7115i = bArr[i2 + 2] & 255;
                    byte b24 = bArr[i2 + 3];
                    int i35 = 0;
                    while (true) {
                        iArr3 = this.f7119m;
                        if (i35 < iArr3.length) {
                            int i36 = this.f7115i;
                            if (i36 != iArr3[i35][0]) {
                                i35++;
                            } else if (i36 != 0) {
                                this.f7114h = i35;
                            }
                        }
                    }
                    if ((b24 & 255) == 0 || this.f7118l != 0) {
                        int i37 = this.f7114h;
                        if (i37 < iArr3.length) {
                            i5 = 255;
                            if (i37 != 255) {
                                l0.b0.l0(iArr3[i37][1], 1);
                            }
                        } else {
                            i5 = 255;
                        }
                        this.f7114h = i5;
                        this.f7118l = 0;
                    } else if (i35 < iArr3.length) {
                        l0.b0.l0(iArr3[i35][1], 0);
                        this.f7118l = 1;
                    }
                } else {
                    this.f7111e = (bArr[i2 + 2] & 255) | 128;
                    byte b25 = bArr[i2 + 3];
                    int i38 = 0;
                    while (true) {
                        iArr2 = this.f7113g;
                        if (i38 < iArr2.length) {
                            int i39 = this.f7111e;
                            if (i39 != iArr2[i38][0]) {
                                i38++;
                            } else if (i39 != 0) {
                                this.f7112f = i38;
                            }
                        }
                    }
                    if ((b25 & 255) == 0) {
                        int i40 = this.f7112f;
                        if (i40 < iArr2.length) {
                            i4 = 255;
                            if (i40 != 255) {
                                l0.b0.l0(iArr2[i40][1], 1);
                            }
                        } else {
                            i4 = 255;
                        }
                        this.f7112f = i4;
                    } else if (i38 < iArr2.length) {
                        l0.b0.l0(iArr2[i38][1], 0);
                    }
                }
                break;
            case 34:
                if (SystemProperties.getInt("persist.fyt.hiworldbuttontype", 0) == 1) {
                    byte b26 = bArr[i2 + 2];
                    byte b27 = bArr[i2 + 3];
                    if (b26 == 1) {
                        int i41 = this.f7116j;
                        if (b27 != i41) {
                            if (b27 > i41) {
                                for (int i42 = 0; i42 < b27 - this.f7116j; i42++) {
                                    l0.b0.l0(7, 0);
                                    l0.b0.l0(7, 1);
                                }
                            } else if (b27 < i41) {
                                for (int i43 = 0; i43 < this.f7116j - b27; i43++) {
                                    l0.b0.l0(8, 0);
                                    l0.b0.l0(8, 1);
                                }
                            }
                            this.f7116j = b27;
                        }
                    } else if (b26 == 2 && b27 != (i6 = this.f7117k)) {
                        if (b27 > i6) {
                            for (int i44 = 0; i44 < b27 - this.f7117k; i44++) {
                                l0.b0.l0(31, 0);
                                l0.b0.l0(31, 1);
                            }
                        } else if (b27 < i6) {
                            for (int i45 = 0; i45 < this.f7117k - b27; i45++) {
                                l0.b0.l0(30, 0);
                                l0.b0.l0(30, 1);
                            }
                        }
                        this.f7117k = b27;
                    }
                } else {
                    int i46 = i2 + 2;
                    if ((bArr[i46] & 255) == 1) {
                        int i47 = M;
                        int i48 = i2 + 3;
                        if (i47 != (bArr[i48] & 255)) {
                            if ((bArr[i48] & 255) == 255 && i47 == 0) {
                                u0.d.M1();
                            } else if (!((bArr[i48] & 255) == 0 && i47 == 255) && i47 >= (bArr[i48] & 255)) {
                                u0.d.M1();
                            } else {
                                u0.d.O1();
                            }
                            M = bArr[i48] & 255;
                        }
                    }
                    if ((bArr[i46] & 255) == 2 || (bArr[i46] & 255) == 3 || (bArr[i46] & 255) == 4 || (bArr[i46] & 255) == 5) {
                        int i49 = N;
                        int i50 = i2 + 3;
                        if (i49 != (bArr[i50] & 255)) {
                            if ((bArr[i50] & 255) == 255 && i49 == 0) {
                                if (u0.b.D == 13) {
                                    i3(3, 1);
                                } else {
                                    l0.b0.w(0);
                                }
                            } else if ((bArr[i50] & 255) == 0 && i49 == 255) {
                                if (u0.b.D == 13) {
                                    i3(4, 1);
                                } else {
                                    l0.b0.R(0);
                                }
                            } else if (i49 < (bArr[i50] & 255)) {
                                if (u0.b.D == 13) {
                                    i3(4, 1);
                                } else {
                                    l0.b0.R(0);
                                }
                            } else if (u0.b.D == 13) {
                                i3(3, 1);
                            } else {
                                l0.b0.w(0);
                            }
                            N = bArr[i50] & 255;
                        }
                    }
                }
                break;
            case 49:
                byte b28 = bArr[i2 + 2];
                byte b29 = bArr[i2 + 3];
                byte b30 = bArr[i2 + 4];
                byte b31 = bArr[i2 + 6];
                byte b32 = bArr[i2 + 7];
                int i51 = i2 + 8;
                byte b33 = bArr[i51];
                int i52 = i2 + 9;
                byte b34 = bArr[i52];
                st.z0(10, (b28 >> 6) & 1);
                st.z0(53, (b28 >> 5) & 1);
                st.z0(42, (b28 >> 4) & 1);
                st.z0(13, (b28 >> 3) & 1);
                st.z0(62, (b28 >> 2) & 1);
                st.z0(11, (b29 >> 6) & 1);
                st.z0(66, (b29 >> 5) & 1);
                st.z0(12, (b29 >> 4) & 1);
                st.z0(67, (b29 >> 1) & 1);
                st.z0(38, (b29 >> 0) & 1);
                st.z0(43, (b30 >> 7) & 1);
                st.z0(65, (b30 >> 4) & 1);
                st.z0(16, (b30 >> 5) & 1);
                st.z0(29, (b30 >> 0) & 3);
                st.z0(30, (b30 >> 2) & 3);
                int i53 = i2 + 5;
                st.z0(31, (bArr[i53] >> 0) & 3);
                st.z0(32, (bArr[i53] >> 2) & 3);
                int i54 = b31 & 255;
                if (i54 != 1) {
                    if (i54 == 3) {
                        i8 = 1;
                        i13 = 1;
                        i9 = 0;
                        i10 = 0;
                        i11 = 0;
                        i7 = 0;
                        i12 = 0;
                        i14 = 0;
                    } else if (i54 == 5) {
                        i11 = 1;
                        i14 = 1;
                        i13 = 1;
                        i8 = 0;
                        i9 = 0;
                        i10 = 0;
                        i7 = 0;
                        i12 = 0;
                    } else if (i54 == 6) {
                        i10 = 1;
                        i14 = 1;
                        i8 = 0;
                        i9 = 0;
                        i11 = 0;
                        i7 = 0;
                        i12 = 0;
                        i13 = 0;
                    } else if (i54 == 11) {
                        i12 = 1;
                        i8 = 0;
                        i9 = 0;
                        i10 = 0;
                        i11 = 0;
                        i7 = 0;
                        i14 = 0;
                        i13 = i14;
                    } else if (i54 != 12) {
                        i8 = 0;
                        i9 = 0;
                        i10 = 0;
                        i11 = 0;
                        i7 = 0;
                        i12 = 0;
                    } else {
                        i9 = 1;
                        i12 = 1;
                        i13 = 1;
                        i8 = 0;
                        i10 = 0;
                        i11 = 0;
                        i7 = 0;
                        i14 = 0;
                    }
                    st.z0(77, i54);
                    st.z0(137, i8);
                    st.z0(136, i9);
                    st.z0(138, i10);
                    st.z0(135, i11);
                    st.z0(49, i7);
                    st.z0(18, i12);
                    st.z0(19, i14);
                    st.z0(20, i13);
                    st.z0(21, b32 & 255);
                    if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                        b33 = bArr[i52];
                        b34 = bArr[i51];
                    }
                    byte b35 = b34;
                    i15 = b33 & 255;
                    if (i15 != 254) {
                        st.z0(27, -2);
                    } else if (i15 != 255) {
                        st.z0(27, i15 * 5);
                    } else {
                        st.z0(27, -3);
                    }
                    i16 = b35 & 255;
                    if (i16 != 254) {
                        st.z0(28, -2);
                    } else if (i16 != 255) {
                        st.z0(28, i16 * 5);
                    } else {
                        st.z0(28, -3);
                    }
                    i17 = bArr[i2 + 10] & 255;
                    if (i17 != 1) {
                        i18 = 1;
                        i19 = 0;
                    } else if (i17 != 2) {
                        if (i17 != 3) {
                            i19 = 0;
                        } else {
                            i19 = 1;
                        }
                        i18 = i19;
                    } else {
                        i19 = 1;
                        i18 = 0;
                    }
                    st.z0(46, i19);
                    st.z0(47, i18);
                    st.z0(44, bArr[i2 + 11] & 255);
                    i20 = bArr[i2 + 12] & 255;
                    if (i20 != 254) {
                        st.z0(40, -2);
                    } else if (i20 != 255) {
                        st.z0(40, i16 * 5);
                    } else {
                        st.z0(40, -3);
                    }
                    if (pt.a()) {
                        int i55 = bArr[i2 + 13] & 255;
                        this.f7108b = i55;
                        h3(i55);
                    }
                } else {
                    i7 = 1;
                    i8 = 0;
                    i9 = 0;
                    i10 = 0;
                    i11 = 0;
                    i12 = 0;
                }
                i14 = i12;
                i13 = i14;
                st.z0(77, i54);
                st.z0(137, i8);
                st.z0(136, i9);
                st.z0(138, i10);
                st.z0(135, i11);
                st.z0(49, i7);
                st.z0(18, i12);
                st.z0(19, i14);
                st.z0(20, i13);
                st.z0(21, b32 & 255);
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    b33 = bArr[i52];
                    b34 = bArr[i51];
                }
                byte b36 = b34;
                i15 = b33 & 255;
                if (i15 != 254) {
                    st.z0(27, -2);
                } else if (i15 != 255) {
                    st.z0(27, i15 * 5);
                } else {
                    st.z0(27, -3);
                }
                i16 = b36 & 255;
                if (i16 != 254) {
                    st.z0(28, -2);
                } else if (i16 != 255) {
                    st.z0(28, i16 * 5);
                } else {
                    st.z0(28, -3);
                }
                i17 = bArr[i2 + 10] & 255;
                if (i17 != 1) {
                    i18 = 1;
                    i19 = 0;
                } else if (i17 != 2) {
                    if (i17 != 3) {
                        i19 = 0;
                    } else {
                        i19 = 1;
                    }
                    i18 = i19;
                } else {
                    i19 = 1;
                    i18 = 0;
                }
                st.z0(46, i19);
                st.z0(47, i18);
                st.z0(44, bArr[i2 + 11] & 255);
                i20 = bArr[i2 + 12] & 255;
                if (i20 != 254) {
                    st.z0(40, -2);
                } else if (i20 != 255) {
                    st.z0(40, i16 * 5);
                } else {
                    st.z0(40, -3);
                }
                if (pt.a()) {
                    int i56 = bArr[i2 + 13] & 255;
                    this.f7108b = i56;
                    h3(i56);
                }
                break;
            case 50:
                int i57 = i2 + 4;
                int i58 = i2 + 5;
                st.z0(156, ((bArr[i57] << 8) & 65280) | (bArr[i58] & 255));
                st.z0(1032, ((bArr[i57] << 8) & 65280) | (bArr[i58] & 255));
                st.z0(155, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 7] & 255));
                st.z0(172, bArr[i2 + 8] & 255);
                st.z0(173, bArr[i2 + 10] & 255);
                st.z0(174, bArr[i2 + 11] & 255);
                st.z0(175, ((bArr[i2 + 12] << 8) & 65280) | (bArr[i2 + 13] & 255));
                st.z0(176, bArr[i2 + 14] & 255);
                st.z0(177, bArr[i2 + 15] & 255);
                break;
            case 52:
                st.z0(180, ((bArr[i2 + 2] << 8) & 65280) | (bArr[i2 + 3] & 255));
                st.z0(181, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
                st.z0(228, bArr[i2 + 6] & 255);
                st.z0(229, bArr[i2 + 7] & 255);
                st.z0(182, bArr[i2 + 13] & 255);
                st.z0(183, bArr[i2 + 14] & 255);
                st.z0(184, bArr[i2 + 15] & 255);
                st.z0(185, bArr[i2 + 16] & 255);
                st.z0(186, bArr[i2 + 21] & 255);
                st.z0(187, bArr[i2 + 22] & 255);
                st.z0(188, bArr[i2 + 23] & 255);
                st.z0(189, bArr[i2 + 24] & 255);
                st.z0(230, bArr[i2 + 25] & 255);
                st.z0(231, bArr[i2 + 26] & 255);
                break;
            case 65:
                if (pt.f9195c == 17) {
                    u0.d.R2(c3(bArr[i2 + 2] & 255));
                    u0.d.S2(c3(bArr[i2 + 3] & 255));
                    u0.d.T2(c3(bArr[i2 + 4] & 255));
                    u0.d.U2(c3(bArr[i2 + 5] & 255));
                    int i59 = i2 + 6;
                    int i60 = bArr[i59] & 255;
                    int i61 = i2 + 7;
                    int i62 = bArr[i61] & 255;
                    int i63 = bArr[i61] & 255;
                    int i64 = i2 + 9;
                    int i65 = bArr[i64] & 255;
                    if (i60 == 0 && i62 == 0 && i63 == 0 && i65 == 0) {
                        u0.d.C2(0);
                    } else if ((l0.c0.f13057g != i60 || l0.c0.f13058h != i62 || l0.c0.f13059i != i63 || l0.c0.f13060j != i65) && u0.b.f17342o == 0) {
                        u0.d.C2(1);
                        l0.c0.f13061k = 4;
                        l0.b0.b(l0.c0.f13062l);
                    }
                    l0.c0.f13057g = i60;
                    l0.c0.f13058h = i62;
                    l0.c0.f13059i = i63;
                    l0.c0.f13060j = i65;
                    u0.d.D2(c3(bArr[i59] & 255));
                    u0.d.E2(c3(bArr[i61] & 255));
                    u0.d.F2(c3(bArr[i61] & 255));
                    u0.d.G2(c3(bArr[i64] & 255));
                } else {
                    u0.d.R2(f3(bArr[i2 + 2] & 255));
                    u0.d.S2(g3(bArr[i2 + 3] & 255));
                    u0.d.T2(g3(bArr[i2 + 4] & 255));
                    u0.d.U2(f3(bArr[i2 + 5] & 255));
                    u0.d.D2(f3(bArr[i2 + 6] & 255));
                    u0.d.E2(e3(bArr[i2 + 7] & 255));
                    u0.d.F2(e3(bArr[i2 + 8] & 255));
                    u0.d.G2(f3(bArr[i2 + 9] & 255));
                }
                break;
            case 67:
                byte b37 = bArr[i2 + 2];
                byte b38 = bArr[i2 + 3];
                byte b39 = bArr[i2 + 4];
                byte b40 = bArr[i2 + 5];
                byte b41 = bArr[i2 + 6];
                byte b42 = bArr[i2 + 7];
                st.z0(220, (((b38 >> 7) & 1) << 8) | ((b39 >> 5) & 1));
                st.z0(98, (((b37 >> 4) & 1) << 8) | ((b40 >> 6) & 3));
                st.z0(99, (((b37 >> 3) & 1) << 8) | ((b40 >> 4) & 3));
                st.z0(100, (((b37 >> 2) & 1) << 8) | ((b40 >> 2) & 3));
                st.z0(101, (((b37 >> 1) & 1) << 8) | ((b40 >> 1) & 1));
                st.z0(102, (((b37 >> 0) & 1) << 8) | ((b40 >> 0) & 1));
                st.z0(103, (((b38 >> 6) & 1) << 8) | ((b41 >> 7) & 1));
                st.z0(104, (((b38 >> 5) & 1) << 8) | ((b41 >> 6) & 1));
                st.z0(105, (((b38 >> 4) & 1) << 8) | ((b41 >> 5) & 1));
                st.z0(162, (((b38 >> 3) & 1) << 8) | ((b41 >> 4) & 1));
                st.z0(106, (((b38 >> 2) & 1) << 8) | ((b41 >> 3) & 1));
                st.z0(107, (((b38 >> 1) & 1) << 8) | ((b41 >> 2) & 1));
                st.z0(108, (((b38 >> 0) & 1) << 8) | ((b41 >> 0) & 3));
                st.z0(109, (((b39 >> 4) & 1) << 8) | ((b42 >> 6) & 3));
                st.z0(110, (((b39 >> 3) & 1) << 8) | ((b42 >> 5) & 1));
                st.z0(111, (((b39 >> 2) & 1) << 8) | ((b42 >> 4) & 1));
                st.z0(112, (((b39 >> 1) & 1) << 8) | ((b42 >> 2) & 3));
                st.z0(113, ((b42 >> 0) & 3) | (((b39 >> 0) & 1) << 8));
                break;
            case 69:
                byte b43 = bArr[i2 + 2];
                byte b44 = bArr[i2 + 3];
                byte b45 = bArr[i2 + 4];
                byte b46 = bArr[i2 + 5];
                byte b47 = bArr[i2 + 6];
                byte b48 = bArr[i2 + 7];
                st.z0(165, (((b43 >> 7) & 1) << 8) | ((b46 >> 6) & 3));
                st.z0(166, (((b43 >> 6) & 1) << 8) | ((b46 >> 4) & 3));
                st.z0(167, (((b43 >> 5) & 1) << 8) | ((b46 >> 2) & 3));
                st.z0(168, ((b46 >> 0) & 3) | (((b43 >> 4) & 1) << 8));
                st.z0(169, (((b43 >> 3) & 1) << 8) | ((b47 >> 7) & 1));
                st.z0(170, (((b43 >> 2) & 1) << 8) | ((b47 >> 6) & 1));
                st.z0(171, (((b43 >> 1) & 1) << 8) | ((b47 >> 5) & 1));
                st.z0(271, (((b43 >> 0) & 1) << 8) | ((b47 >> 4) & 1));
                st.z0(222, (((b44 >> 7) & 1) << 8) | ((b48 >> 7) & 1));
                st.z0(223, (((b44 >> 6) & 1) << 8) | ((b48 >> 6) & 1));
                st.z0(224, (((b44 >> 5) & 1) << 8) | ((b48 >> 4) & 3));
                st.z0(221, (((b44 >> 4) & 1) << 8) | ((b48 >> 3) & 1));
                st.z0(232, (((b44 >> 2) & 1) << 8) | ((b48 >> 1) & 3));
                st.z0(233, ((b48 >> 0) & 1) | (((b44 >> 1) & 1) << 8));
                st.z0(263, (b44 >> 0) & 1);
                st.z0(264, (b45 >> 6) & 1);
                st.z0(265, (b45 >> 5) & 1);
                st.z0(266, (b45 >> 4) & 1);
                st.z0(267, (b45 >> 3) & 1);
                st.z0(268, (b45 >> 2) & 1);
                st.z0(i.a.Theme_findOnPageNextDrawable, (b45 >> 1) & 1);
                st.z0(i.a.Theme_findOnPagePreviousDrawable, (b45 >> 0) & 1);
                break;
            case 72:
                if (pt.f9195c == 17) {
                    int i66 = i2 + 2;
                    st.z0(212, bArr[i66] & 255);
                    if (this.J != ((bArr[i66] >> 6) & 1)) {
                        int i67 = (bArr[i66] >> 6) & 1;
                        this.J = i67;
                        if (i67 == 1 && !this.K) {
                            this.K = true;
                            u3();
                        }
                    }
                    int i68 = i2 + 4;
                    int i69 = i2 + 9;
                    st.z0(213, (((bArr[i68] << 8) & 65280) | (bArr[i69] & 255)) & 65535);
                    int i70 = i2 + 5;
                    int i71 = i2 + 10;
                    st.z0(214, ((bArr[i71] & 255) | ((bArr[i70] << 8) & 65280)) & 65535);
                    int i72 = i2 + 6;
                    int i73 = i2 + 11;
                    st.z0(215, ((bArr[i73] & 255) | ((bArr[i72] << 8) & 65280)) & 65535);
                    int i74 = i2 + 7;
                    int i75 = i2 + 12;
                    st.z0(216, 65535 & ((bArr[i75] & 255) | (65280 & (bArr[i74] << 8))));
                    int i76 = SystemProperties.getInt("persist.syu.reversetaiya", 0);
                    int i77 = (bArr[i68] & 255) + (bArr[i69] & 255);
                    int i78 = (bArr[i70] & 255) + (bArr[i71] & 255);
                    int i79 = (bArr[i72] & 255) + (bArr[i73] & 255);
                    int i80 = (bArr[i74] & 255) + (bArr[i75] & 255);
                    if (i76 == 0) {
                        o1.x[] xVarArr = pt.f9201f;
                        o1.x.C(xVarArr, 1049, new int[]{8, ((i77 * 4) / 10) | GLES10.GL_MODULATE}, null, null);
                        o1.x.C(xVarArr, 1049, new int[]{8, ((i78 * 4) / 10) | GLES10.GL_TEXTURE_ENV_MODE}, null, null);
                        o1.x.C(xVarArr, 1049, new int[]{8, ((i79 * 4) / 10) | GLES10.GL_TEXTURE_ENV}, null, null);
                        o1.x.C(xVarArr, 1049, new int[]{8, ((i80 * 4) / 10) | 9216}, null, null);
                    } else if (i76 != 1) {
                        o1.x[] xVarArr2 = pt.f9201f;
                        o1.x.C(xVarArr2, 1049, new int[]{8, (i77 / 10) | 256}, null, null);
                        o1.x.C(xVarArr2, 1049, new int[]{8, (i78 / 10) | 512}, null, null);
                        o1.x.C(xVarArr2, 1049, new int[]{8, (i79 / 10) | 768}, null, null);
                        o1.x.C(xVarArr2, 1049, new int[]{8, (i80 / 10) | 1024}, null, null);
                    } else {
                        o1.x[] xVarArr3 = pt.f9201f;
                        o1.x.C(xVarArr3, 1049, new int[]{8, ((i77 * 1000) / 6895) | 4352}, null, null);
                        o1.x.C(xVarArr3, 1049, new int[]{8, ((i78 * 1000) / 6895) | GLES10.GL_AMBIENT}, null, null);
                        o1.x.C(xVarArr3, 1049, new int[]{8, ((i79 * 1000) / 6895) | 4864}, null, null);
                        o1.x.C(xVarArr3, 1049, new int[]{8, ((i80 * 1000) / 6895) | 5120}, null, null);
                    }
                }
                break;
            case 94:
                st.z0(BluetoothClass.Device.COMPUTER_HANDHELD_PC_PDA, bArr[i2 + 2] & 255);
                st.z0(273, bArr[i2 + 3] & 255);
                st.z0(274, bArr[i2 + 4] & 255);
                st.z0(275, bArr[i2 + 5] & 255);
                st.z0(BluetoothClass.Device.COMPUTER_PALM_SIZE_PC_PDA, bArr[i2 + 6] & 255);
                break;
            case 96:
                byte b49 = bArr[i2 + 2];
                byte b50 = bArr[i2 + 3];
                st.z0(218, (b49 >> 7) & 1);
                st.z0(163, (((b49 >> 6) & 1) << 8) | ((b50 >> 7) & 1));
                st.z0(157, (((b49 >> 5) & 1) << 8) | ((b50 >> 5) & 3));
                st.z0(126, (((b49 >> 4) & 1) << 8) | ((b50 >> 4) & 1));
                st.z0(127, (((b49 >> 3) & 1) << 8) | ((b50 >> 3) & 1));
                st.z0(128, (((b49 >> 2) & 1) << 8) | ((b50 >> 2) & 1));
                st.z0(129, (((b49 >> 1) & 1) << 8) | ((b50 >> 1) & 1));
                st.z0(130, ((b50 >> 0) & 1) | (((b49 >> 0) & 1) << 8));
                break;
            case 98:
                byte b51 = bArr[i2 + 2];
                byte b52 = bArr[i2 + 3];
                byte b53 = bArr[i2 + 4];
                byte b54 = bArr[i2 + 5];
                st.z0(158, (((b51 >> 4) & 1) << 8) | ((b52 >> 4) & 1));
                int i81 = ((b51 >> 3) & 1) << 8;
                st.z0(178, ((b52 >> 6) & 3) | i81);
                st.z0(179, (((b51 >> 7) & 1) << 8) | ((b52 >> 5) & 1));
                st.z0(159, (((b51 >> 6) & 1) << 8) | ((b53 >> 6) & 3));
                st.z0(114, (((b51 >> 2) & 1) << 8) | ((b53 >> 4) & 3));
                st.z0(115, (((b51 >> 1) & 1) << 8) | ((b53 >> 2) & 3));
                st.z0(116, ((b53 >> 0) & 3) | (((b51 >> 0) & 1) << 8));
                st.z0(139, (((b51 >> 5) & 1) << 8) | ((b54 >> 5) & 7));
                st.z0(117, (((b52 >> 3) & 1) << 8) | ((b54 >> 4) & 1));
                st.z0(118, (((b52 >> 2) & 1) << 8) | ((b54 >> 3) & 1));
                st.z0(160, ((b54 >> 2) & 1) | i81);
                st.z0(119, (((b52 >> 1) & 1) << 8) | ((b54 >> 1) & 1));
                st.z0(120, ((b54 >> 0) & 1) | (((b52 >> 0) & 1) << 8));
                break;
            case 100:
                st.z0(196, (((bArr[i2 + 2] >> 7) & 1) << 8) | ((bArr[i2 + 12] >> 7) & 1));
                int i82 = i2 + 3;
                int i83 = i2 + 13;
                st.z0(197, (((bArr[i82] >> 7) & 1) << 8) | ((bArr[i83] >> 7) & 1));
                st.z0(226, (((bArr[i82] >> 6) & 1) << 8) | ((bArr[i83] >> 5) & 3));
                st.z0(227, (((bArr[i82] >> 5) & 1) << 8) | ((bArr[i83] >> 3) & 3));
                st.z0(225, (((bArr[i82] >> 4) & 1) << 8) | ((bArr[i83] >> 2) & 1));
                st.z0(234, (((bArr[i82] >> 3) & 1) << 8) | ((bArr[i83] >> 1) & 1));
                int i84 = i2 + 4;
                int i85 = i2 + 14;
                st.z0(198, (((bArr[i84] >> 7) & 1) << 8) | ((bArr[i85] >> 7) & 1));
                st.z0(199, (((bArr[i84] >> 6) & 1) << 8) | ((bArr[i85] >> 6) & 1));
                st.z0(219, (((bArr[i84] >> 5) & 1) << 8) | ((bArr[i85] >> 5) & 1));
                st.z0(235, (((bArr[i84] >> 4) & 1) << 8) | ((bArr[i85] >> 4) & 1));
                st.z0(236, (((bArr[i84] >> 3) & 1) << 8) | ((bArr[i85] >> 3) & 1));
                int i86 = i2 + 5;
                int i87 = i2 + 15;
                st.z0(200, (((bArr[i86] >> 7) & 1) << 8) | ((bArr[i87] >> 7) & 1));
                st.z0(201, (((bArr[i86] >> 6) & 1) << 8) | ((bArr[i87] >> 6) & 1));
                st.z0(202, (((bArr[i86] >> 5) & 1) << 8) | ((bArr[i87] >> 5) & 1));
                st.z0(203, (((bArr[i86] >> 4) & 1) << 8) | ((bArr[i87] >> 4) & 1));
                st.z0(204, (((bArr[i86] >> 3) & 1) << 8) | ((bArr[i87] >> 3) & 1));
                st.z0(205, (((bArr[i86] >> 2) & 1) << 8) | ((bArr[i87] >> 2) & 1));
                st.z0(206, (((bArr[i86] >> 1) & 1) << 8) | ((bArr[i87] >> 1) & 1));
                int i88 = i2 + 6;
                int i89 = i2 + 16;
                st.z0(207, (((bArr[i88] >> 6) & 3) << 8) | ((bArr[i89] >> 6) & 3));
                st.z0(208, (((bArr[i88] >> 4) & 3) << 8) | ((bArr[i89] >> 4) & 3));
                int i90 = i2 + 7;
                int i91 = i2 + 17;
                st.z0(209, (((bArr[i90] >> 7) & 1) << 8) | ((bArr[i91] >> 7) & 1));
                st.z0(210, (((bArr[i90] >> 6) & 1) << 8) | ((bArr[i91] >> 6) & 1));
                st.z0(211, (((bArr[i90] >> 5) & 1) << 8) | ((bArr[i91] >> 5) & 1));
                st.z0(237, (bArr[i91] >> 4) & 1);
                st.z0(238, (bArr[i91] >> 3) & 1);
                st.z0(239, (bArr[i91] >> 2) & 1);
                st.z0(240, (bArr[i91] >> 1) & 1);
                st.z0(i.a.Theme_actionModeShareDrawable, (bArr[i91] >> 0) & 1);
                int i92 = i2 + 18;
                st.z0(i.a.Theme_actionModeFindDrawable, (bArr[i92] >> 7) & 1);
                st.z0(i.a.Theme_actionModeWebSearchDrawable, (bArr[i92] >> 6) & 1);
                st.z0(i.a.Theme_actionModePopupWindowStyle, (bArr[i92] >> 5) & 1);
                st.z0(i.a.Theme_preferenceFragmentStyle, (bArr[i92] >> 4) & 1);
                st.z0(i.a.Theme_preferencePanelStyle, (bArr[i92] >> 3) & 1);
                st.z0(i.a.Theme_preferenceHeaderPanelStyle, (bArr[i92] >> 2) & 1);
                st.z0(248, (bArr[i92] >> 1) & 1);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f7123q.j();
        o1.h.f16860a.d(this.H);
        st.r0(this.I);
        st.r0(O);
        w0.e.f17810a.d(O);
        w0.e.f17814e.d(O);
        u0.c.f17381m.d(this.C);
        l0.b0.p0(this.D);
        u0.c.f17374f.d(this.A);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 277) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 36) {
            z.k.s(227, 4, 95, iArr[0], iArr[1], iArr[2], iArr[3]);
            return;
        }
        switch (i2) {
            case 0:
                if (T2(iArr, 2)) {
                    if (!SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                        z.k.s(227, 2, 61, iArr[0], iArr[1]);
                        return;
                    }
                    switch (iArr[0]) {
                        case 13:
                            z.k.s(227, 2, 61, 15, iArr[1]);
                            break;
                        case 14:
                            z.k.s(227, 2, 61, 16, iArr[1]);
                            break;
                        case 15:
                            z.k.s(227, 2, 61, 13, iArr[1]);
                            break;
                        case 16:
                            z.k.s(227, 2, 61, 14, iArr[1]);
                            break;
                        default:
                            z.k.s(227, 2, 61, iArr[0], iArr[1]);
                            break;
                    }
                    return;
                }
                return;
            case 1:
                if (T2(iArr, 2)) {
                    z.k.s(227, 2, 68, iArr[0], iArr[1]);
                    return;
                }
                return;
            case 2:
                if (T2(iArr, 2)) {
                    z.k.s(227, 2, 99, iArr[0], iArr[1]);
                    return;
                }
                return;
            case 3:
                if (T2(iArr, 2)) {
                    z.k.s(227, 2, 97, iArr[0], iArr[1]);
                    return;
                }
                return;
            case 4:
                if (T2(iArr, 2)) {
                    z.k.s(227, 2, 202, iArr[0], iArr[1]);
                    return;
                }
                return;
            case 5:
                if (T2(iArr, 2)) {
                    z.k.s(227, 2, 173, iArr[0], iArr[1]);
                    return;
                }
                return;
            case 6:
                if (T2(iArr, 1)) {
                    z.k.s(227, 1, 155, iArr[0]);
                    return;
                }
                return;
            case 7:
                break;
            case 8:
                if (T2(iArr, 1)) {
                    z.k.s(227, 2, 157, 2, iArr[0]);
                }
                break;
            case 9:
                z.k.s(227, 2, 154, 1, iArr[0]);
                return;
            case 10:
                z.k.s(227, 2, 10, 1, iArr[0]);
                return;
            case 11:
                j3(iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], iArr[6], iArr[7], iArr[8], iArr[9]);
                return;
            case 12:
                z.k.s(227, 6, 44, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5]);
                return;
            default:
                return;
        }
        if (iArr == null || iArr.length <= 2) {
            return;
        }
        z.k.s(227, 3, 175, iArr[0], iArr[1], iArr[2]);
    }

    public final void d3(int i2) {
        Z0(0, new int[]{i2, 1}, null, null);
        Z0(0, new int[]{i2, 0}, null, null);
    }

    public final void j3(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
        P = i2;
        Q = i3;
        R = i4;
        S = i5;
        T = i6;
        U = i8;
        V = i9;
        W = i10;
        X = i11;
        z.k.s(227, 10, 110, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11);
        st.z0(254, P);
        int iB = this.f7123q.b(1, 0);
        int i12 = P;
        if (iB != i12) {
            this.f7123q.g(1, i12);
        }
        st.z0(255, Q);
        int iB2 = this.f7123q.b(2, 0);
        int i13 = Q;
        if (iB2 != i13) {
            this.f7123q.g(2, i13);
        }
        st.z0(256, R);
        int iB3 = this.f7123q.b(3, 0);
        int i14 = R;
        if (iB3 != i14) {
            this.f7123q.g(3, i14);
        }
        st.z0(257, S);
        int iB4 = this.f7123q.b(4, 0);
        int i15 = S;
        if (iB4 != i15) {
            this.f7123q.g(4, i15);
        }
        st.z0(258, T);
        int iB5 = this.f7123q.b(5, 0);
        int i16 = T;
        if (iB5 != i16) {
            this.f7123q.g(5, i16);
        }
        st.z0(259, U);
        int iB6 = this.f7123q.b(6, 0);
        int i17 = U;
        if (iB6 != i17) {
            this.f7123q.g(6, i17);
        }
        st.z0(260, V);
        int iB7 = this.f7123q.b(7, 0);
        int i18 = V;
        if (iB7 != i18) {
            this.f7123q.g(7, i18);
        }
        st.z0(261, W);
        int iB8 = this.f7123q.b(8, 0);
        int i19 = W;
        if (iB8 != i19) {
            this.f7123q.g(8, i19);
        }
        st.z0(262, X);
        int iB9 = this.f7123q.b(9, 0);
        int i20 = X;
        if (iB9 != i20) {
            this.f7123q.g(9, i20);
        }
    }

    public final void u3() {
        try {
            if (st.j0().equals("com.syu.carinfo.wc.ziyouguang.Wc_372_TireAct")) {
                return;
            }
            Intent intent = new Intent();
            intent.setClassName("com.syu.canbus", "com.syu.carinfo.wc.ziyouguang.Wc_372_TireAct");
            intent.addCategory(Intent.CATEGORY_DEFAULT);
            intent.setFlags(268435456);
            App.c().startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
