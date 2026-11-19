package module.canbus;

import android.drm.DrmManagerClient;
import android.net.wifi.BatchedScanSettings;
import android.os.Process;
import android.os.SystemProperties;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;
import java.util.Calendar;
import java.util.TimeZone;
import k0.nt;
import k0.ot;
import k0.pt;
import k0.st;
import o1.o0;

/* JADX INFO: loaded from: classes2.dex */
public class b extends nt {
    public static final int[] A = {0, 2, 4, 6, 8, 10, 12, 14, 16, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45};
    public static final int[] B = {0, 1, 3, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 17, 19, 20};
    public static final o1.f<h> C = new o1.f<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static int f13695r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f13696s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f13697t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static int f13698u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static int f13699v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static int f13700w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static int f13701x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static int f13702y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static int f13703z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13705c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f13706d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{5, 18}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 25}, new int[]{10, 56}, new int[]{11, 56}, new int[]{12, 6}, new int[]{13, 35}, new int[]{14, 34}, new int[]{15, 25}, new int[]{16, 26}, new int[]{18, 13}, new int[]{48, 25}, new int[]{49, 1}, new int[]{50, 38}, new int[]{51, 24}, new int[]{52, 55}, new int[]{53, 24}, new int[]{54, 21}, new int[]{55, 54}, new int[]{56, 18}, new int[]{57, 3}, new int[]{58, 4}, new int[]{59, 25}, new int[]{64, 25}, new int[]{65, 3}, new int[]{66, 4}, new int[]{131, 4}, new int[]{132, 3}, new int[]{133, 67}, new int[]{134, 68}, new int[]{135, 25}, new int[]{136, 2}, new int[]{137, 12}, new int[]{60, 7}, new int[]{61, 8}, new int[]{62, 81}, new int[]{63, 80}, new int[]{129, 7}, new int[]{130, 8}, new int[]{138, 7}, new int[]{139, 8}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f13707e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f13708f = new RunnableC0072b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f13709g = new c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte f13710h = 8;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f13711i = new d();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f13712j = new e();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f13713k = new f();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public o1.g0 f13714l = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f13715m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f13716n = 100;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f13717o = new g();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f13718p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f13719q;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a3();
        }
    }

    /* JADX INFO: renamed from: module.canbus.b$b, reason: collision with other inner class name */
    public class RunnableC0072b implements Runnable {
        public RunnableC0072b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z.k.s(227, 144, 1, 39);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.G3();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(b.this.f13712j);
            b.this.f13710h = (byte) 8;
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar = b.this;
            byte b2 = (byte) (bVar.f13710h - 1);
            bVar.f13710h = b2;
            if (b2 <= 0) {
                l0.b0.p0(bVar.f13712j);
                b.this.f13710h = (byte) 8;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                b bVar2 = b.this;
                bVar2.d3(bVar2.f13714l.b(1, 1));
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
            int i2 = !DateFormat.is24HourFormat(App.c()) ? 1 : 0;
            byte b2 = (byte) time.hour;
            byte b3 = (byte) time.minute;
            byte b4 = (byte) time.second;
            if (i2 != 0 && b2 > 12) {
                b2 = (byte) (b2 - 12);
            }
            z.k.s(227, 198, 8, 1, (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN), (byte) (time.month + 1), (byte) time.monthDay, (byte) (((i2 << 7) | b2) & 255), (byte) (b3 & 255), (byte) (b4 & 255), (byte) ((((byte) (Calendar.getInstance(TimeZone.getDefault()).get(9) == 0 ? 0 : 1)) << 7) | 64));
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (pt.a()) {
                b.u3(b.this);
                if (b.this.f13719q == 10) {
                    b.this.f13719q = 0;
                    b.this.F3();
                }
                if (b.this.f13716n > 100) {
                    b.z3(b.this);
                    if (b.this.f13718p == b.this.f13716n / 100) {
                        b.this.f13718p = 0;
                        return;
                    }
                }
                int i2 = u0.b.f17301a0;
                int i3 = u0.b.f17315f;
                int i4 = y0.f.f18050i;
                if (i2 == 0 || i3 == 0 || i4 == 1) {
                    int unused = b.f13699v = b.A[0];
                } else {
                    int unused2 = b.f13699v = b.A[o0.a(y0.f.f18032c, 0, 36)];
                }
                if (b.this.f8513a.f8825b == 1 && (b.f13698u != b.f13699v || b.f13696s != i4)) {
                    int unused3 = b.f13696s = i4;
                    b.this.G3();
                }
                b bVar = b.this;
                if (bVar.f8513a.f8826c == 1) {
                    bVar.R2(null);
                    if (b.f13700w == b.f13702y && b.f13701x == b.f13703z) {
                        return;
                    }
                    int unused4 = b.f13700w = b.f13702y;
                    int unused5 = b.f13701x = b.f13703z;
                    b.this.H3();
                }
            }
        }
    }

    public static class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f13727a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f13728b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f13729c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f13730d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f13731e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f13732f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f13733g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f13734h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f13735i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f13736j;

        public h(int i2, int i3) {
            this.f13727a = i2;
            this.f13729c = i3;
        }

        public synchronized void a(int i2) {
            this.f13736j = i2;
            if (!this.f13728b) {
                this.f13728b = true;
                o1.k.a().postDelayed(this, this.f13729c);
            }
        }

        public synchronized void b(int i2, int i3, int i4, int i5, int i6, int i7) {
            this.f13730d = i2;
            this.f13731e = i4;
            this.f13732f = i3;
            this.f13734h = i5;
            this.f13735i = i6;
            this.f13733g = i7;
            if (!this.f13728b) {
                this.f13728b = true;
                o1.k.a().postDelayed(this, this.f13729c);
            }
        }

        @Override // java.lang.Runnable
        public synchronized void run() {
            if (this.f13727a == 2) {
                z.k.s(227, 196, 1, this.f13736j);
                this.f13728b = false;
            } else {
                z.k.s(227, 199, 6, 0, this.f13732f, this.f13731e, 10, 10, 10);
                this.f13728b = false;
            }
        }
    }

    public static void D3(int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        h hVarC = C.c(i2);
        if (hVarC != null) {
            hVarC.b(i3 == 0 ? 1 : 0, i4, i5, i6, i7, i8);
        }
    }

    public static void E3(int i2, int i3) {
        h hVarC = C.c(i2);
        if (hVarC != null) {
            hVarC.a(i3);
        }
    }

    public static /* synthetic */ int u3(b bVar) {
        int i2 = bVar.f13719q;
        bVar.f13719q = i2 + 1;
        return i2;
    }

    public static /* synthetic */ int z3(b bVar) {
        int i2 = bVar.f13718p;
        bVar.f13718p = i2 + 1;
        return i2;
    }

    public final void F3() {
        G3();
        H3();
    }

    public final synchronized void G3() {
        if (this.f8513a.f8825b == 0) {
            return;
        }
        if (u0.b.f17301a0 == 0) {
            return;
        }
        int i2 = f13698u;
        int i3 = f13699v;
        if (i2 < i3) {
            f13698u = i2 + 1;
            this.f13719q = 0;
        } else if (i2 > i3) {
            f13698u = i2 - 1;
            this.f13719q = 0;
        } else {
            f13698u = i3;
        }
        if (f13696s == 1) {
            E3(2, f13698u | 128);
        } else {
            E3(2, f13698u & 127);
        }
    }

    public final synchronized void H3() {
        if (this.f8513a.f8826c == 0) {
            return;
        }
        D3(1, f13697t, f13700w, f13701x, 10, 10, 10);
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void N2() {
        if (((pt.f9191a >> 16) & 65535) != 2) {
            y0.f.C0 = 18;
        } else {
            y0.f.C0 = 30;
        }
    }

    @Override // k0.nt
    public void R2(int[] iArr) {
        if (pt.a() && this.f8513a.f8826c == 1) {
            int[] iArr2 = B;
            f13702y = iArr2[o0.a(y0.f.f18056l, 0, 16)];
            f13703z = iArr2[o0.a(y0.f.f18052j, 0, 16)];
        }
    }

    @Override // k0.nt
    public void S2() {
        if (pt.a()) {
            st.A(this.f13707e);
            st.A(this.f13708f);
            w0.e.f17810a.a(this.f13707e, 1);
        }
        this.f13714l.a();
        d3(this.f13714l.b(1, 1));
        u0.c.f17381m.a(this.f13711i, 1);
        if (pt.f9195c != 2) {
            ot otVar = this.f8513a;
            otVar.f8824a = new String[]{"com.syu.canbus"};
            otVar.f8828e = 0;
            otVar.f8829f = 1;
            otVar.f8830g = 0;
            otVar.f8825b = 0;
            otVar.f8826c = 0;
            otVar.f8827d = 0;
        } else {
            ot otVar2 = this.f8513a;
            otVar2.f8824a = new String[]{"com.syu.canbus"};
            otVar2.f8828e = 0;
            otVar2.f8829f = 1;
            otVar2.f8830g = 0;
            otVar2.f8825b = 1;
            otVar2.f8826c = 1;
            otVar2.f8827d = 1;
            if (pt.a()) {
                init();
                l0.b0.a(this.f13717o);
                F3();
                y0.g.f18089d.a(this.f13709g, 1);
            }
        }
        this.f8513a.f8838o = 0;
        st.A(this.f13713k);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 39) {
            if (pt.a()) {
                int i4 = bArr[i2 + 2] & 255;
                u0.d.A3((i4 & 128) != 0 ? 1000 - ((256 - i4) * 10) : (i4 * 10) + 1000);
            }
            return;
        }
        if (b2 == 41) {
            if (pt.a()) {
                byte b3 = bArr[i2 + 2];
                return;
            }
            return;
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        int i5 = 0;
        if (b2 == 80) {
            int i6 = i2 + 2;
            int i7 = (bArr[i6] >> 6) & 3;
            if (i7 != 0) {
                st.a(1);
            } else if (i7 == 0) {
                st.a(0);
            }
            st.z0(Process.MEDIA_UID, (bArr[i6] >> 6) & 3);
            int i8 = i2 + 3;
            st.z0(100, (bArr[i8] >> 7) & 1);
            st.z0(101, (bArr[i8] >> 6) & 1);
            st.z0(102, (bArr[i8] >> 3) & 3);
            st.z0(103, (bArr[i8] >> 0) & 3);
            return;
        }
        switch (b2) {
            case 32:
                if (pt.a()) {
                    byte b4 = bArr[i2 + 2];
                    byte b5 = bArr[i2 + 3];
                    this.f13705c = b4 & 255;
                    int i9 = 0;
                    while (true) {
                        iArr = this.f13706d;
                        if (i9 < iArr.length) {
                            int i10 = this.f13705c;
                            if (i10 != iArr[i9][0]) {
                                i9++;
                            } else if (i10 != 0) {
                                this.f13704b = i9;
                            }
                        }
                    }
                    int i11 = this.f13705c;
                    if (i11 != 50) {
                        if (i11 != 129) {
                            if (i11 != 130) {
                                if (i11 != 138) {
                                    if (i11 != 139) {
                                        switch (i11) {
                                            case 59:
                                            case 61:
                                                break;
                                            case 60:
                                                break;
                                            case 62:
                                                for (int i12 = 0; i12 < (b5 & 255); i12++) {
                                                    l0.b0.l0(31, 0);
                                                }
                                                l0.b0.l0(31, 1);
                                                break;
                                            case 63:
                                                for (int i13 = 0; i13 < (b5 & 255); i13++) {
                                                    l0.b0.l0(30, 0);
                                                }
                                                l0.b0.l0(30, 1);
                                                break;
                                            default:
                                                if ((b5 & 255) == 0) {
                                                    int i14 = this.f13704b;
                                                    if (i14 < iArr.length && i14 != 255) {
                                                        l0.b0.l0(iArr[i14][1], 1);
                                                    }
                                                    this.f13704b = 255;
                                                } else if (i9 < iArr.length) {
                                                    l0.b0.l0(iArr[i9][1], 0);
                                                }
                                                break;
                                        }
                                    }
                                }
                            }
                        }
                        while (i5 < (b5 & 255)) {
                            l0.b0.l0(7, 0);
                            i5++;
                        }
                        l0.b0.l0(7, 1);
                        break;
                    }
                    while (i5 < (b5 & 255)) {
                        l0.b0.l0(8, 0);
                        i5++;
                    }
                    l0.b0.l0(8, 1);
                }
                break;
            case 33:
                byte b6 = bArr[i2 + 2];
                st.z0(10, (b6 >> 7) & 1);
                st.z0(53, (b6 >> 6) & 1);
                st.z0(12, (b6 >> 5) & 1);
                st.z0(13, (b6 >> 3) & 1);
                st.z0(14, (b6 >> 2) & 1);
                st.z0(65, (b6 >> 0) & 1);
                byte b7 = bArr[i2 + 3];
                st.z0(18, (b7 >> 7) & 1);
                st.z0(19, (b7 >> 6) & 1);
                st.z0(20, (b7 >> 5) & 1);
                st.z0(21, (b7 >> 0) & 15);
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    st.z0(27, bArr[i2 + 5] & 255);
                    st.z0(28, bArr[i2 + 4] & 255);
                } else {
                    st.z0(27, bArr[i2 + 4] & 255);
                    st.z0(28, bArr[i2 + 5] & 255);
                }
                st.z0(55, (bArr[i2 + 6] >> 6) & 1);
                break;
            case 34:
                if (pt.a()) {
                    u0.d.R2(c3(bArr[i2 + 2] & 255));
                    u0.d.S2(c3(bArr[i2 + 3] & 255));
                    u0.d.T2(c3(bArr[i2 + 4] & 255));
                    u0.d.U2(c3(bArr[i2 + 5] & 255));
                }
                break;
            case 35:
                if (pt.a()) {
                    u0.d.D2(c3(bArr[i2 + 2] & 255));
                    u0.d.E2(c3(bArr[i2 + 3] & 255));
                    u0.d.F2(c3(bArr[i2 + 4] & 255));
                    u0.d.G2(c3(bArr[i2 + 5] & 255));
                }
                break;
            case 36:
                byte b8 = bArr[i2 + 3];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (b8 >> 1) & 1);
                    st.z0(2, b8 & 1);
                } else {
                    st.z0(1, b8 & 1);
                    st.z0(2, (b8 >> 1) & 1);
                }
                st.z0(3, (b8 >> 2) & 1);
                st.z0(4, (b8 >> 3) & 1);
                st.z0(5, (b8 >> 4) & 1);
                st.z0(0, (b8 >> 5) & 1);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        st.r0(this.f13707e);
        st.r0(this.f13708f);
        w0.e.f17810a.d(this.f13707e);
        st.r0(this.f13713k);
        l0.b0.o0(this.f13717o);
        y0.g.f18089d.d(this.f13709g);
        u0.c.f17381m.d(this.f13711i);
        l0.b0.p0(this.f13712j);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 104) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 1) {
            if (T2(iArr, 2)) {
                z.k.s(227, 132, 2, iArr[0], iArr[1]);
            }
        } else {
            if (i2 == 2) {
                d3(iArr[0]);
                return;
            }
            if (i2 == 1005 && iArr != null && iArr.length > 0) {
                if (iArr[0] <= 4) {
                    z.k.s(227, -124, 2, 1, iArr[0] + 4);
                } else {
                    z.k.s(227, -124, 2, 1, iArr[0] - 4);
                }
            }
        }
    }

    @Override // k0.nt
    public void Z2(int i2) {
        if (pt.a() && this.f8513a.f8825b == 1) {
            f13699v = A[o0.a(i2, 0, 36)];
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00aa  */
    public final void a3() {
        int i2;
        int[] iArr = new int[10];
        int i3 = 0;
        iArr[0] = 192;
        iArr[1] = 8;
        b3(iArr);
        switch (u0.b.D) {
            case 1:
                int i4 = w0.d.f17792i;
                int i5 = w0.d.f17793j;
                int i6 = w0.d.f17791h;
                if (i6 == 65536) {
                    iArr[4] = 1;
                } else if (i6 != 65537) {
                    if (i6 == 65538) {
                        iArr[4] = 3;
                    } else if (i6 == 0) {
                        iArr[4] = 17;
                    } else if (i6 == 1) {
                        iArr[4] = 18;
                    }
                    iArr[5] = i4 & 255;
                    iArr[6] = (i4 >> 8) & 255;
                    i2 = i5 % 6;
                    if (i2 == 0 || i5 == 0) {
                        iArr[7] = i2;
                    } else {
                        iArr[7] = 6;
                    }
                    iArr[8] = 0;
                    iArr[9] = 0;
                } else {
                    iArr[4] = 2;
                }
                i5 -= 65536;
                iArr[5] = i4 & 255;
                iArr[6] = (i4 >> 8) & 255;
                i2 = i5 % 6;
                if (i2 == 0) {
                    iArr[7] = i2;
                } else {
                    iArr[7] = i2;
                }
                iArr[8] = 0;
                iArr[9] = 0;
                break;
            case 2:
            case 5:
            case 6:
            case 7:
                iArr[4] = 0;
                iArr[5] = 0;
                iArr[6] = 0;
                iArr[7] = 0;
                iArr[8] = 0;
                iArr[9] = 0;
                break;
            case 4:
                int i7 = o0.e.C;
                iArr[4] = (i7 >> 8) & 255;
                iArr[5] = i7 & 255;
                iArr[6] = 0;
                int i8 = o0.e.f16789r;
                iArr[7] = i8 / BatchedScanSettings.MAX_INTERVAL_SEC;
                iArr[8] = (i8 % BatchedScanSettings.MAX_INTERVAL_SEC) / 60;
                iArr[9] = i8 % 60;
                break;
            case 8:
            case 9:
                int i9 = u0.b.v3;
                iArr[4] = (i9 >> 8) & 255;
                iArr[5] = i9 & 255;
                iArr[6] = 0;
                int i10 = u0.b.w3;
                iArr[7] = i10 / BatchedScanSettings.MAX_INTERVAL_SEC;
                iArr[8] = (i10 % BatchedScanSettings.MAX_INTERVAL_SEC) / 60;
                iArr[9] = i10 % 60;
                break;
        }
        int[] iArr2 = new int[11];
        iArr2[0] = 227;
        while (i3 < 10) {
            int i11 = i3 + 1;
            iArr2[i11] = iArr[i3];
            i3 = i11;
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
            case 9:
            default:
                iArr[2] = 12;
                iArr[3] = 48;
                break;
            case 4:
                int i2 = o0.e.H;
                if (i2 == 1) {
                    iArr[2] = 2;
                    iArr[3] = 19;
                } else if (i2 == 2) {
                    iArr[2] = 8;
                    iArr[3] = 19;
                } else if (i2 == 3) {
                    iArr[2] = 8;
                    iArr[3] = 19;
                }
                break;
            case 5:
                iArr[2] = 7;
                iArr[3] = 48;
                break;
            case 6:
                iArr[2] = 12;
                iArr[3] = 34;
                break;
            case 7:
                iArr[2] = 6;
                iArr[3] = 18;
                break;
            case 8:
            case 10:
                iArr[2] = 8;
                iArr[3] = 19;
                break;
        }
    }

    public final int c3(int i2) {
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

    public void d3(int i2) {
        f13695r = i2;
        st.z0(98, i2);
        int iB = this.f13714l.b(1, 1);
        int i3 = f13695r;
        if (iB != i3) {
            this.f13714l.g(1, i3);
        }
        z.k.s(227, 198, 8, 2, i2, 0, 0, 0, 0, 0, 0);
    }

    public final void init() {
        o1.f<h> fVar = C;
        fVar.f(1, new h(1, 100));
        fVar.f(2, new h(2, 100));
    }
}
