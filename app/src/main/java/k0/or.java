package k0;

import android.bluetooth.BluetoothClass;
import android.content.Intent;
import android.net.ProxyProperties;
import android.net.wifi.BatchedScanSettings;
import android.os.SystemProperties;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;
import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public class or extends nt {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static int f8779w;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8781c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8780b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8782d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[][] f8783e = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{7, 2}, new int[]{9, 18}, new int[]{10, 26}, new int[]{21, 6}, new int[]{22, 29}, new int[]{23, 21}, new int[]{24, 12}, new int[]{25, 54}, new int[]{135, 25}, new int[]{96, 3}, new int[]{100, 4}, new int[]{102, 3}, new int[]{98, 4}, new int[]{103, 32}, new int[]{101, 33}, new int[]{99, 33}, new int[]{97, 32}, new int[]{112, 16}, new int[]{113, 6}, new int[]{114, 1}, new int[]{115, 5}, new int[]{116, 31}, new int[]{117, 30}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8784f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f8785g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f8786h = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public o1.g0 f8787i = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f8788j = 2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8789k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f8790l = new c();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f8791m = new d();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Runnable f8792n = new e();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f8793o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f8794p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f8795q = new f();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Runnable f8796r = new g();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Runnable f8797s = new h();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f8798t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f8799u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f8800v = ProxyProperties.LOCAL_EXCL_LIST;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            or orVar = or.this;
            int i2 = orVar.f8780b;
            if (i2 > 0) {
                orVar.f8780b = i2 - 1;
            }
            if (orVar.f8780b == 0) {
                orVar.a3();
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            or.this.c3();
            or.this.f8780b = 4;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(or.this.f8791m);
            or.this.f8789k = 5;
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            or orVar = or.this;
            int i2 = orVar.f8789k - 1;
            orVar.f8789k = i2;
            if (i2 <= 0) {
                l0.b0.p0(orVar.f8791m);
                or.this.f8789k = 5;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                z.k.s(227, 144, 1, 48);
                or orVar2 = or.this;
                orVar2.w3(orVar2.f8787i.b(2, 0));
                switch (pt.f9191a) {
                    case 2752966:
                        z.k.s(227, 226, 1, 0);
                        break;
                    case 2818502:
                        z.k.s(227, 226, 1, 1);
                        break;
                    case 2884038:
                        z.k.s(227, 226, 1, 2);
                        break;
                    case 2949574:
                        z.k.s(227, 226, 1, 3);
                        break;
                    case 3015110:
                        z.k.s(227, 226, 1, 4);
                        break;
                    case 3080646:
                        z.k.s(227, 226, 1, 5);
                        break;
                    case 3146182:
                        z.k.s(227, 226, 1, 6);
                        break;
                    case 3211718:
                        z.k.s(227, 226, 1, 7);
                        break;
                    case 3277254:
                        z.k.s(227, 226, 1, 8);
                        break;
                    case 3342790:
                        z.k.s(227, 226, 1, 9);
                        break;
                    case 3408326:
                        z.k.s(227, 226, 1, 10);
                        break;
                    case 3473862:
                        z.k.s(227, 226, 1, 11);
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
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            long millis = time.toMillis(false) / 10000;
            int i2 = !DateFormat.is24HourFormat(App.c()) ? 1 : 0;
            if (or.this.f8793o == millis && or.this.f8794p == i2) {
                return;
            }
            or.this.f8793o = millis;
            or.this.f8794p = i2;
            z.k.s(227, -58, 4, 1, (byte) time.hour, (byte) time.minute, (byte) ((((byte) (Calendar.getInstance(TimeZone.getDefault()).get(9) == 0 ? 0 : 1)) << 7) | (i2 << 6)));
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            or.this.u3((byte) 112, u0.b.l3);
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            or.this.u3((byte) 113, u0.b.m3);
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2;
            boolean z2;
            int i3 = h0.c.E;
            boolean z3 = true;
            boolean z4 = i3 == 5 || i3 == 3 || i3 == 4;
            switch (i3) {
                case 0:
                default:
                    i2 = 0;
                    break;
                case 1:
                case 2:
                case 6:
                    i2 = 2;
                    break;
                case 3:
                case 4:
                case 5:
                    i2 = 1;
                    break;
            }
            if (or.this.f8798t != i2) {
                or.this.f8798t = i2;
                z2 = true;
            } else {
                z2 = false;
            }
            if (or.this.f8800v.equals(h0.c.f2498h)) {
                z3 = z2;
            } else {
                or.this.f8800v = h0.c.f2498h;
                if (or.this.f8800v == null) {
                    or.this.f8800v = ProxyProperties.LOCAL_EXCL_LIST;
                    z3 = z2;
                }
            }
            if (z3) {
                or orVar = or.this;
                orVar.x3(orVar.f8798t, or.this.f8800v);
                if (or.this.f8799u != z4) {
                    or.this.f8799u = z4;
                    or.this.f8798t = 0;
                }
            }
        }
    }

    @Override // k0.nt
    public void S2() {
        this.f8787i.a();
        st.A(this.f8792n);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 0;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8838o = 1;
        otVar.f8832i = 0;
        if (pt.f9191a == 3473862) {
            otVar.f8832i = 1;
        }
        u0.c.f17381m.a(this.f8790l, 1);
        u0.c.f17383o.a(this.f8795q, 1);
        u0.c.f17384p.a(this.f8796r, 1);
        h0.d.f2525c.a(this.f8797s, 1);
        h0.d.f2523a.a(this.f8797s, 1);
        st.A(this.f8785g);
        y0.g.f18089d.a(this.f8786h, 1);
        y0.g.f18090e.a(this.f8786h, 1);
        w0.e.f17810a.a(this.f8785g, 1);
        w0.e.f17814e.a(this.f8785g, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == -111) {
            int i4 = bArr[i2 + 2] & 255;
            if (this.f8784f != i4) {
                if (i4 == 1) {
                    if (!st.j0().equals("com.syu.carinfo.xp.xiandai.XiandaiSosPage")) {
                        v3();
                        if (y0.f.f18050i != 1) {
                            l0.b0.l0(12, 0);
                            l0.b0.l0(12, 1);
                        }
                    }
                } else if (i4 == 0 && st.j0().equals("com.syu.carinfo.xp.xiandai.XiandaiSosPage")) {
                    l0.b0.l0(6, 0);
                    l0.b0.l0(6, 1);
                    if (y0.f.f18050i == 1) {
                        l0.b0.l0(12, 0);
                        l0.b0.l0(12, 1);
                    }
                }
                this.f8784f = i4;
            }
            return;
        }
        if (b2 == -109) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            byte b5 = bArr[i2 + 4];
            byte b6 = bArr[i2 + 5];
            byte b7 = bArr[i2 + 6];
            byte b8 = bArr[i2 + 7];
            byte b9 = bArr[i2 + 8];
            byte b10 = bArr[i2 + 9];
            byte b11 = bArr[i2 + 10];
            st.z0(98, b3);
            st.z0(99, b4);
            st.z0(100, b5);
            st.z0(101, b6);
            st.z0(102, b7);
            st.z0(103, b8);
            st.z0(104, b9);
            st.z0(105, b10);
            st.z0(106, b11);
            return;
        }
        if (b2 == 41) {
            st.i(bArr[i2 + 2] & 255, bArr[i2 + 3] & 255, true, 5824);
            return;
        }
        if (b2 == 104) {
            st.z0(1032, (bArr[i2 + 2] & 255) + ((bArr[i2 + 3] << 8) & 65280));
            return;
        }
        if (b2 == 106) {
            st.z0(1031, (bArr[i2 + 2] & 255) + ((bArr[i2 + 3] << 8) & 65280));
            return;
        }
        if (b2 == 116) {
            int i5 = i2 + 2;
            st.z0(107, (bArr[i5] >> 4) & 1);
            st.z0(108, (bArr[i5] >> 3) & 1);
            st.z0(109, (bArr[i5] >> 2) & 1);
            st.z0(110, (bArr[i5] >> 1) & 1);
            st.z0(111, (bArr[i5] >> 0) & 1);
            int i6 = i2 + 3;
            st.z0(112, (bArr[i6] >> 0) & 7);
            st.z0(113, (bArr[i6] >> 3) & 7);
            st.z0(114, (bArr[i6] >> 6) & 3);
            int i7 = i2 + 4;
            st.z0(115, (bArr[i7] >> 0) & 3);
            st.z0(116, (bArr[i7] >> 2) & 3);
            st.z0(117, (bArr[i7] >> 4) & 3);
            st.z0(118, (bArr[i7] >> 6) & 1);
            int i8 = i2 + 5;
            st.z0(119, (bArr[i8] >> 0) & 7);
            st.z0(120, (bArr[i8] >> 3) & 1);
            return;
        }
        if (b2 == 47) {
            d3(bArr[i2 + 2] & 255);
            return;
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        switch (b2) {
            case 32:
                byte b12 = bArr[i2 + 2];
                byte b13 = bArr[i2 + 3];
                this.f8782d = b12 & 255;
                int i9 = 0;
                while (true) {
                    iArr = this.f8783e;
                    if (i9 < iArr.length) {
                        int i10 = this.f8782d;
                        if (i10 != iArr[i9][0]) {
                            i9++;
                        } else if (i10 != 0) {
                            this.f8781c = i9;
                        }
                    }
                }
                int i11 = b13 & 255;
                if (i11 != 1) {
                    if (i11 == 0) {
                        int i12 = this.f8781c;
                        if (i12 < iArr.length && i12 != 255) {
                            l0.b0.l0(iArr[i12][1], 1);
                        }
                        this.f8781c = 255;
                    }
                } else if (i9 < iArr.length) {
                    l0.b0.l0(iArr[i9][1], 0);
                }
                break;
            case 33:
                byte b14 = bArr[i2 + 2];
                st.z0(10, (b14 >> 7) & 1);
                st.z0(11, (b14 >> 6) & 1);
                st.z0(12, (b14 >> 5) & 1);
                st.z0(16, (b14 >> 4) & 1);
                st.z0(13, (b14 >> 3) & 1);
                st.z0(14, (b14 >> 2) & 1);
                st.z0(15, (b14 >> 1) & 1);
                byte b15 = bArr[i2 + 3];
                st.z0(18, (b15 >> 7) & 1);
                st.z0(19, (b15 >> 6) & 1);
                st.z0(20, (b15 >> 5) & 1);
                byte b16 = bArr[i2 + 6];
                st.z0(37, 3 & (b16 >> 6));
                st.z0(65, (b16 >> 4) & 1);
                st.z0(53, (b16 >> 2) & 1);
                st.z0(21, (15 & b15) | (16 & b16));
                int i13 = i2 + 4;
                int i14 = bArr[i13] & 255;
                int i15 = i2 + 5;
                int i16 = bArr[i15] & 255;
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    i14 = bArr[i15] & 255;
                    i16 = bArr[i13] & 255;
                }
                if (i14 == 0) {
                    st.z0(27, -2);
                } else if (i14 == 127) {
                    st.z0(27, -3);
                } else if (i14 == 255) {
                    st.z0(27, -1);
                } else if (pt.f9203g[37] == 1) {
                    st.z0(27, i14 * 10);
                } else {
                    st.z0(27, i14 * 5);
                }
                if (i16 == 0) {
                    st.z0(28, -2);
                } else if (i16 == 127) {
                    st.z0(28, -3);
                } else if (i16 == 255) {
                    st.z0(28, -1);
                } else if (pt.f9203g[37] == 1) {
                    st.z0(28, i16 * 10);
                } else {
                    st.z0(28, i16 * 5);
                }
                int i17 = bArr[i2 + 7] & 255;
                u0.d.B3(SystemProperties.getInt("persist.fyt.temperature", 0) == 1 ? (((((i17 & 128) != 0 ? 1320 - ((256 - i17) * 18) : (i17 * 18) + 1320) / 10) * 10) | 268435456) & (-1) : (i17 & 128) != 0 ? 1000 - ((256 - i17) * 10) : ((i17 & 255) * 10) + 1000);
                break;
            case 34:
                u0.d.R2(l0.c0.K0(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.K0(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.K0(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.K0(bArr[i2 + 5] & 255));
                break;
            case 35:
                int i18 = i2 + 2;
                int i19 = bArr[i18] & 255;
                int i20 = i2 + 3;
                int i21 = bArr[i20] & 255;
                int i22 = i2 + 4;
                int i23 = bArr[i22] & 255;
                int i24 = i2 + 5;
                int i25 = bArr[i24] & 255;
                if (i19 == 0 && i21 == 0 && i23 == 0 && i25 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i19 || l0.c0.f13058h != i21 || l0.c0.f13059i != i23 || l0.c0.f13060j != i25) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i19;
                l0.c0.f13058h = i21;
                l0.c0.f13059i = i23;
                l0.c0.f13060j = i25;
                u0.d.D2(l0.c0.K0(bArr[i18] & 255));
                u0.d.E2(l0.c0.K0(bArr[i20] & 255));
                u0.d.F2(l0.c0.K0(bArr[i22] & 255));
                u0.d.G2(l0.c0.K0(bArr[i24] & 255));
                break;
            case 36:
                byte b17 = bArr[i2 + 2];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (b17 >> 7) & 1);
                    st.z0(2, (b17 >> 6) & 1);
                } else {
                    st.z0(1, (b17 >> 6) & 1);
                    st.z0(2, (b17 >> 7) & 1);
                }
                st.z0(4, (b17 >> 5) & 1);
                st.z0(3, (b17 >> 4) & 1);
                st.z0(5, (b17 >> 3) & 1);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f8787i.j();
        st.r0(this.f8792n);
        u0.c.f17383o.d(this.f8795q);
        u0.c.f17384p.d(this.f8796r);
        h0.d.f2525c.d(this.f8797s);
        h0.d.f2523a.d(this.f8797s);
        st.r0(this.f8785g);
        y0.g.f18089d.d(this.f8786h);
        y0.g.f18090e.d(this.f8786h);
        w0.e.f17810a.d(this.f8785g);
        w0.e.f17814e.d(this.f8785g);
        u0.c.f17381m.d(this.f8790l);
        l0.b0.p0(this.f8791m);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 122) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            if (T2(iArr, 2)) {
                z.k.s(227, -32, 2, iArr[0], iArr[1]);
                return;
            }
            return;
        }
        if (i2 == 1) {
            if (T2(iArr, 2)) {
                z.k.s(227, -125, 2, iArr[0], iArr[1]);
                return;
            }
            return;
        }
        if (i2 == 2) {
            if (T2(iArr, 1)) {
                z.k.s(227, -112, 1, iArr[0]);
                return;
            }
            return;
        }
        if (i2 == 3) {
            if (T2(iArr, 2)) {
                if (iArr[0] == 15) {
                    w3(iArr[1]);
                    return;
                } else {
                    z.k.s(227, -28, 2, iArr[0], iArr[1]);
                    return;
                }
            }
            return;
        }
        if (i2 == 1003 && iArr != null && iArr.length > 0) {
            int[] iArr2 = new int[5];
            iArr2[0] = 227;
            iArr2[1] = -58;
            iArr2[2] = 2;
            iArr2[3] = 2;
            iArr2[4] = (byte) (iArr[0] != 0 ? 2 : 1);
            z.k.s(iArr2);
        }
    }

    public final void a3() {
        int[] iArr = new int[10];
        int i2 = 0;
        iArr[0] = 192;
        iArr[1] = 8;
        b3(iArr);
        int i3 = u0.b.D;
        if (i3 == 1) {
            int i4 = w0.d.f17792i;
            int i5 = w0.d.f17793j & 255;
            int i6 = w0.d.f17791h;
            if (i6 == 65536) {
                iArr[4] = 1;
            } else if (i6 == 65537) {
                iArr[4] = 2;
            } else if (i6 == 65538) {
                iArr[4] = 0;
            } else if (i6 == 0 || i6 == 1) {
                iArr[4] = 16;
            }
            iArr[5] = i4 & 255;
            iArr[6] = (i4 >> 8) & 255;
            iArr[7] = (i5 % 6) + 1;
            iArr[8] = 0;
            iArr[9] = 0;
        } else if (i3 != 4) {
            if (i3 == 8 || i3 == 9) {
                int i7 = u0.b.v3;
                iArr[4] = i7 & 255;
                iArr[5] = (i7 >> 8) & 255;
                int i8 = u0.b.u3;
                iArr[6] = i8 & 255;
                iArr[7] = (i8 >> 8) & 255;
                int i9 = u0.b.w3;
                iArr[8] = i9 / 60;
                iArr[9] = i9 % 60;
            }
        } else if (o0.e.H == 1) {
            iArr[4] = 0;
            iArr[5] = o0.e.B & 255;
            iArr[6] = o0.e.C & 255;
            int i10 = o0.e.f16789r;
            iArr[7] = i10 / BatchedScanSettings.MAX_INTERVAL_SEC;
            iArr[8] = (i10 % BatchedScanSettings.MAX_INTERVAL_SEC) / 60;
            iArr[9] = i10 % 60;
        } else {
            int i11 = o0.e.C;
            iArr[4] = i11 & 255;
            iArr[5] = (i11 >> 8) & 255;
            int i12 = o0.e.B;
            iArr[6] = i12 & 255;
            iArr[7] = (i12 >> 8) & 255;
            int i13 = o0.e.f16789r;
            iArr[8] = i13 / 60;
            iArr[9] = i13 % 60;
        }
        int[] iArr2 = new int[11];
        iArr2[0] = 227;
        while (i2 < 10) {
            int i14 = i2 + 1;
            iArr2[i14] = iArr[i2];
            i2 = i14;
        }
        z.k.s(iArr2);
    }

    public final void b3(int[] iArr) {
        if (iArr == null || iArr.length < 3) {
            return;
        }
        switch (u0.b.D) {
            case 1:
                iArr[2] = 1;
                iArr[3] = 1;
                break;
            case 2:
                iArr[2] = 11;
                iArr[3] = 0;
                break;
            case 3:
                iArr[2] = 11;
                iArr[3] = 0;
                break;
            case 4:
                int i2 = o0.e.H;
                if (i2 == 1) {
                    iArr[2] = 2;
                    iArr[3] = 16;
                } else if (i2 == 2) {
                    iArr[2] = 8;
                    iArr[3] = 17;
                } else if (i2 == 3) {
                    iArr[2] = 8;
                    iArr[3] = 17;
                }
                break;
            case 5:
                iArr[2] = 7;
                iArr[3] = 48;
                break;
            case 6:
                iArr[2] = 3;
                iArr[3] = 0;
                break;
            case 7:
                iArr[2] = 6;
                iArr[3] = 18;
                break;
            case 8:
            case 10:
                iArr[2] = 8;
                iArr[3] = 16;
                break;
            case 9:
            default:
                iArr[2] = 0;
                iArr[3] = 0;
                break;
        }
    }

    public final void c3() {
        int i2 = 0;
        int[] iArr = {196, 1, y0.f.C0};
        if (y0.f.f18050i == 1 || y0.f.C0 == 0) {
            iArr[2] = 128;
        }
        if (y0.f.C0 > 36) {
            iArr[2] = 36;
        }
        int[] iArr2 = new int[4];
        iArr2[0] = 227;
        while (i2 < 3) {
            int i3 = i2 + 1;
            iArr2[i3] = iArr[i2];
            i2 = i3;
        }
        z.k.s(iArr2);
    }

    public final void d3(int i2) {
        switch (i2) {
            case 1:
                if (u0.b.D == 1) {
                    w0.f.J(28, 30);
                } else {
                    o1.u.x0();
                }
                break;
            case 2:
                if (u0.b.D == 1) {
                    w0.f.J(28, 28);
                } else {
                    o1.u.x0();
                }
                break;
            case 3:
                if (u0.b.D == 1) {
                    w0.f.J(28, 29);
                } else {
                    o1.u.x0();
                }
                break;
            case 4:
                o1.u.E();
                break;
            case 5:
            case 6:
                o1.u.i();
                break;
            case 7:
                o1.u.q();
                break;
            case 8:
                o1.u.j();
                break;
            case 9:
                if (u0.b.D == 1) {
                    w0.f.J(28, 27);
                } else {
                    o1.u.x0();
                }
                break;
            case 10:
                o1.u.i();
                break;
            case 14:
                o1.u.Z0();
                break;
            case 15:
                c.f.e().c(BluetoothClass.Device.PHONE_ISDN);
                break;
            case 17:
                if (h0.c.E != 5) {
                    h0.c.f2486b.h(0);
                } else {
                    h0.c.f2486b.h(1);
                }
                break;
            case 18:
                h0.c.f2486b.h(1);
                break;
        }
    }

    public final void u3(byte b2, String str) {
        if (str == null) {
            return;
        }
        int length = str.length();
        int i2 = length << 1;
        byte[] bArr = new byte[i2];
        for (int i3 = 0; i3 < length; i3++) {
            int iCodePointAt = str.codePointAt(i3);
            int i4 = i3 << 1;
            bArr[i4] = (byte) ((iCodePointAt >> 8) & 255);
            bArr[i4 + 1] = (byte) (iCodePointAt & 255);
        }
        int[] iArr = new int[(i2 & 255) + 5];
        iArr[0] = -29;
        iArr[1] = b2;
        iArr[2] = (byte) (i2 + 1);
        iArr[3] = 17;
        for (int i5 = 0; i5 < i2; i5++) {
            iArr[4 + i5] = bArr[i5];
        }
        z.k.s(iArr);
    }

    public final void v3() {
        try {
            if (st.j0().equals("com.syu.carinfo.xp.xiandai.XiandaiSosPage")) {
                return;
            }
            Intent intent = new Intent();
            intent.setClassName("com.syu.canbus", "com.syu.carinfo.xp.xiandai.XiandaiSosPage");
            intent.addCategory(Intent.CATEGORY_DEFAULT);
            intent.setFlags(268435456);
            App.c().startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void w3(int i2) {
        if (i2 < 0) {
            i2 = 0;
        } else if (i2 > 1) {
            i2 = 1;
        }
        z.k.s(227, 228, 2, 15, (byte) i2);
        f8779w = i2;
        st.z0(121, i2);
        int iB = this.f8787i.b(2, 0);
        int i3 = f8779w;
        if (iB != i3) {
            this.f8787i.g(2, i3);
        }
    }

    public final void x3(int i2, String str) {
        if (str == null) {
            return;
        }
        char[] charArray = str.toCharArray();
        int[] iArr = new int[charArray.length + 5];
        iArr[0] = -29;
        iArr[1] = -59;
        iArr[2] = (byte) (charArray.length + 2);
        iArr[3] = (byte) i2;
        iArr[4] = 1;
        for (int i3 = 0; i3 < str.length(); i3++) {
            iArr[5 + i3] = (byte) charArray[i3];
        }
        z.k.s(iArr);
    }
}
