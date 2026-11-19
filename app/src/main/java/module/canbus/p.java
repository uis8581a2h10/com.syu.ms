package module.canbus;

import android.drm.DrmManagerClient;
import android.net.wifi.BatchedScanSettings;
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
public class p extends nt {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static int f14627p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int f14628q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static int f14629r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f14630s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f14631t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static int f14632u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static int f14633v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static int f14634w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int[] f14635x = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 35};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f14636y = {0, 1, 3, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 17, 19, 20};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final o1.f<h> f14637z = new o1.f<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14639c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f14640d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{5, 18}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 25}, new int[]{10, 56}, new int[]{11, 56}, new int[]{12, 6}, new int[]{13, 35}, new int[]{14, 34}, new int[]{15, 25}, new int[]{16, 26}, new int[]{18, 13}, new int[]{48, 25}, new int[]{49, 1}, new int[]{50, 38}, new int[]{51, 24}, new int[]{52, 55}, new int[]{53, 24}, new int[]{54, 21}, new int[]{55, 54}, new int[]{56, 18}, new int[]{57, 3}, new int[]{58, 4}, new int[]{59, 25}, new int[]{64, 25}, new int[]{65, 3}, new int[]{66, 4}, new int[]{131, 4}, new int[]{132, 3}, new int[]{133, 67}, new int[]{134, 68}, new int[]{135, 25}, new int[]{136, 2}, new int[]{137, 12}, new int[]{60, 7}, new int[]{61, 8}, new int[]{62, 81}, new int[]{63, 80}, new int[]{129, 7}, new int[]{130, 8}, new int[]{138, 7}, new int[]{139, 8}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f14641e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f14642f = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f14643g = new c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte f14644h = 5;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f14645i = new d();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f14646j = new e();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f14647k = new f();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f14648l = 100;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f14649m = new g();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f14650n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f14651o;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17342o == 1) {
                z.k.s(227, 144, 1, 38);
                z.k.s(227, 144, 4, 38, 0, 0, 0);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            p.this.a3();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z.k.s(227, 144, 1, 39);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(p.this.f14646j);
            p.this.f14644h = (byte) 5;
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            p pVar = p.this;
            byte b2 = (byte) (pVar.f14644h - 1);
            pVar.f14644h = b2;
            if (b2 > 0) {
                z.k.s(227, 129, 1, u0.b.f17301a0);
            } else {
                l0.b0.p0(pVar.f14646j);
                p.this.f14644h = (byte) 5;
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
                p.p3(p.this);
                if (p.this.f14651o == 10) {
                    p.this.f14651o = 0;
                    p.this.D3();
                }
                if (p.this.f14648l > 100) {
                    p.u3(p.this);
                    if (p.this.f14650n == p.this.f14648l / 100) {
                        p.this.f14650n = 0;
                        return;
                    }
                }
                int i2 = u0.b.f17301a0;
                int i3 = u0.b.f17315f;
                int i4 = y0.f.f18050i;
                if (i2 == 0 || i3 == 0 || i4 == 1) {
                    int unused = p.f14630s = p.f14635x[0];
                } else {
                    int unused2 = p.f14630s = p.f14635x[o0.a(y0.f.f18032c, 0, 36)];
                }
                if (p.this.f8513a.f8825b == 1 && (p.f14629r != p.f14630s || p.f14627p != i4)) {
                    int unused3 = p.f14627p = i4;
                    p.this.E3();
                }
                p pVar = p.this;
                if (pVar.f8513a.f8826c == 1) {
                    pVar.R2(null);
                    if (p.f14631t == p.f14633v && p.f14632u == p.f14634w) {
                        return;
                    }
                    int unused4 = p.f14631t = p.f14633v;
                    int unused5 = p.f14632u = p.f14634w;
                    p.this.F3();
                }
            }
        }
    }

    public static class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f14660b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f14661c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f14662d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f14663e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f14664f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f14665g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f14666h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f14667i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f14668j;

        public h(int i2, int i3) {
            this.f14659a = i2;
            this.f14661c = i3;
        }

        public synchronized void a(int i2) {
            this.f14668j = i2;
            if (!this.f14660b) {
                this.f14660b = true;
                o1.k.a().postDelayed(this, this.f14661c);
            }
        }

        public synchronized void b(int i2, int i3, int i4, int i5, int i6, int i7) {
            this.f14662d = i2;
            this.f14663e = i4;
            this.f14664f = i3;
            this.f14666h = i5;
            this.f14667i = i6;
            this.f14665g = i7;
            if (!this.f14660b) {
                this.f14660b = true;
                o1.k.a().postDelayed(this, this.f14661c);
            }
        }

        @Override // java.lang.Runnable
        public synchronized void run() {
            if (this.f14659a == 2) {
                z.k.s(227, 196, 1, this.f14668j);
                this.f14660b = false;
            } else {
                z.k.s(227, 199, 6, 0, this.f14664f, this.f14663e, 10, 10, 10);
                this.f14660b = false;
            }
        }
    }

    public static void B3(int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        h hVarC = f14637z.c(i2);
        if (hVarC != null) {
            hVarC.b(i3 == 0 ? 1 : 0, i4, i5, i6, i7, i8);
        }
    }

    public static void C3(int i2, int i3) {
        h hVarC = f14637z.c(i2);
        if (hVarC != null) {
            hVarC.a(i3);
        }
    }

    public static /* synthetic */ int p3(p pVar) {
        int i2 = pVar.f14651o;
        pVar.f14651o = i2 + 1;
        return i2;
    }

    public static /* synthetic */ int u3(p pVar) {
        int i2 = pVar.f14650n;
        pVar.f14650n = i2 + 1;
        return i2;
    }

    public final void D3() {
        E3();
        F3();
    }

    public final synchronized void E3() {
        if (this.f8513a.f8825b == 0) {
            return;
        }
        int i2 = f14629r;
        int i3 = f14630s;
        if (i2 < i3) {
            f14629r = i2 + 1;
            this.f14651o = 0;
        } else if (i2 > i3) {
            f14629r = i2 - 1;
            this.f14651o = 0;
        } else {
            f14629r = i3;
        }
        if (f14627p == 1) {
            C3(2, f14629r | 128);
        } else {
            C3(2, f14629r & 127);
        }
    }

    public final synchronized void F3() {
        if (this.f8513a.f8826c == 0) {
            return;
        }
        B3(1, f14628q, f14631t, f14632u, 10, 10, 10);
    }

    public final void G3(int i2, int... iArr) {
        if (iArr == null) {
            return;
        }
        int length = iArr.length;
        int[] iArr2 = new int[length + 3];
        iArr2[0] = 227;
        iArr2[1] = i2;
        iArr2[2] = length;
        for (int i3 = 0; i3 < length; i3++) {
            iArr2[i3 + 3] = iArr[i3];
        }
        z.k.s(iArr2);
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void N2() {
        int i2 = pt.f9195c;
        if (i2 == 2 || i2 == 9) {
            y0.f.C0 = 36;
        } else {
            y0.f.C0 = 18;
        }
    }

    @Override // k0.nt
    public void R2(int[] iArr) {
        if (pt.a() && this.f8513a.f8826c == 1) {
            int[] iArr2 = f14636y;
            f14633v = iArr2[o0.a(y0.f.f18056l, 0, 16)];
            f14634w = iArr2[o0.a(y0.f.f18052j, 0, 16)];
        }
    }

    @Override // k0.nt
    public void S2() {
        if (pt.a()) {
            st.A(this.f14642f);
            st.A(this.f14643g);
            w0.e.f17810a.a(this.f14642f, 1);
            st.z(this.f14641e);
            u0.c.f17381m.a(this.f14645i, 1);
        }
        st.A(this.f14647k);
        int i2 = pt.f9195c;
        if (i2 != 2 && i2 != 9) {
            ot otVar = this.f8513a;
            otVar.f8824a = null;
            otVar.f8828e = 1;
            otVar.f8829f = 1;
            otVar.f8830g = 1;
            otVar.f8825b = 0;
            otVar.f8826c = 0;
            otVar.f8827d = 0;
            return;
        }
        ot otVar2 = this.f8513a;
        otVar2.f8824a = null;
        otVar2.f8828e = 1;
        otVar2.f8829f = 1;
        otVar2.f8830g = 1;
        otVar2.f8825b = 1;
        otVar2.f8826c = 1;
        otVar2.f8827d = 1;
        if (pt.a()) {
            init();
            l0.b0.a(this.f14649m);
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4 = 0;
        switch (bArr[i2]) {
            case 32:
                if (pt.a()) {
                    byte b2 = bArr[i2 + 2];
                    byte b3 = bArr[i2 + 3];
                    this.f14639c = b2 & 255;
                    int i5 = 0;
                    while (true) {
                        iArr = this.f14640d;
                        if (i5 < iArr.length) {
                            int i6 = this.f14639c;
                            if (i6 != iArr[i5][0]) {
                                i5++;
                            } else if (i6 != 0) {
                                this.f14638b = i5;
                            }
                        }
                    }
                    int i7 = this.f14639c;
                    if (i7 != 50) {
                        if (i7 != 138 && i7 != 129) {
                            if (i7 != 130) {
                                switch (i7) {
                                    case 59:
                                    case 61:
                                        break;
                                    case 60:
                                        break;
                                    case 62:
                                        for (int i8 = 0; i8 < (b3 & 255); i8++) {
                                            l0.b0.l0(31, 0);
                                        }
                                        l0.b0.l0(31, 1);
                                        break;
                                    case 63:
                                        for (int i9 = 0; i9 < (b3 & 255); i9++) {
                                            l0.b0.l0(30, 0);
                                        }
                                        l0.b0.l0(30, 1);
                                        break;
                                    default:
                                        if ((b3 & 255) == 0) {
                                            int i10 = this.f14638b;
                                            if (i10 < iArr.length && i10 != 255) {
                                                l0.b0.l0(iArr[i10][1], 1);
                                            }
                                            this.f14638b = 255;
                                        } else if (i5 < iArr.length) {
                                            l0.b0.l0(iArr[i5][1], 0);
                                        }
                                        break;
                                }
                            }
                        }
                        while (i4 < (b3 & 255)) {
                            l0.b0.l0(7, 0);
                            i4++;
                        }
                        l0.b0.l0(7, 1);
                        break;
                    }
                    while (i4 < (b3 & 255)) {
                        l0.b0.l0(8, 0);
                        i4++;
                    }
                    l0.b0.l0(8, 1);
                }
                break;
            case 33:
                byte b4 = bArr[i2 + 2];
                st.z0(10, (b4 >> 7) & 1);
                st.z0(53, (b4 >> 6) & 1);
                st.z0(12, (b4 >> 5) & 1);
                st.z0(13, (b4 >> 3) & 1);
                st.z0(14, (b4 >> 2) & 1);
                st.z0(65, (b4 >> 0) & 1);
                byte b5 = bArr[i2 + 3];
                st.z0(18, (b5 >> 7) & 1);
                st.z0(19, (b5 >> 6) & 1);
                st.z0(20, (b5 >> 5) & 1);
                st.z0(21, (b5 >> 0) & 15);
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    st.z0(27, bArr[i2 + 5] & 255);
                    st.z0(28, bArr[i2 + 4] & 255);
                } else {
                    st.z0(27, bArr[i2 + 4] & 255);
                    st.z0(28, bArr[i2 + 5] & 255);
                }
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
                    int i11 = i2 + 2;
                    int i12 = bArr[i11] & 255;
                    int i13 = i2 + 3;
                    int i14 = bArr[i13] & 255;
                    int i15 = i2 + 4;
                    int i16 = bArr[i15] & 255;
                    int i17 = i2 + 5;
                    int i18 = bArr[i17] & 255;
                    if (i12 == 0 && i14 == 0 && i16 == 0 && i18 == 0) {
                        u0.d.C2(0);
                    } else if ((l0.c0.f13057g != i12 || l0.c0.f13058h != i14 || l0.c0.f13059i != i16 || l0.c0.f13060j != i18) && u0.b.f17342o == 0) {
                        u0.d.C2(1);
                        l0.c0.f13061k = 4;
                        l0.b0.b(l0.c0.f13062l);
                    }
                    l0.c0.f13057g = i12;
                    l0.c0.f13058h = i14;
                    l0.c0.f13059i = i16;
                    l0.c0.f13060j = i18;
                    u0.d.D2(c3(bArr[i11] & 255));
                    u0.d.E2(c3(bArr[i13] & 255));
                    u0.d.F2(c3(bArr[i15] & 255));
                    u0.d.G2(c3(bArr[i17] & 255));
                }
                break;
            case 36:
                byte b6 = bArr[i2 + 3];
                st.z0(0, (b6 >> 5) & 1);
                st.z0(5, (b6 >> 4) & 1);
                st.z0(4, (b6 >> 3) & 1);
                st.z0(3, (b6 >> 2) & 1);
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (b6 >> 1) & 1);
                    st.z0(2, (b6 >> 0) & 1);
                } else {
                    st.z0(1, (b6 >> 0) & 1);
                    st.z0(2, (b6 >> 1) & 1);
                }
                break;
            case 38:
                st.o(bArr[i2 + 2], false, 100);
                break;
            case 39:
                if (pt.a()) {
                    byte b7 = bArr[i2 + 2];
                    int i19 = b7 & 128;
                    int i20 = b7 & 255;
                    u0.d.A3(i19 != 0 ? 1000 - ((255 - (i20 - 1)) * 10) : (i20 * 10) + 1000);
                }
                break;
            case 41:
                if (pt.a()) {
                    byte b8 = bArr[i2 + 2];
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        st.r0(this.f14647k);
        st.r0(this.f14643g);
        st.r0(this.f14642f);
        w0.e.f17810a.d(this.f14642f);
        st.r0(this.f14641e);
        l0.b0.o0(this.f14649m);
        u0.c.f17381m.d(this.f14645i);
        l0.b0.p0(this.f14646j);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 99) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0 && iArr != null && iArr.length > 1) {
            G3(i.a.Theme_preferenceFragmentStyle, iArr);
        }
    }

    @Override // k0.nt
    public void Z2(int i2) {
        if (pt.a() && this.f8513a.f8825b == 1) {
            f14630s = f14635x[o0.a(i2, 0, 36)];
        }
    }

    public final void a3() {
        int[] iArr = new int[10];
        int i2 = 0;
        iArr[0] = 192;
        iArr[1] = 8;
        b3(iArr);
        switch (u0.b.D) {
            case 1:
                int i3 = w0.d.f17792i;
                int i4 = w0.d.f17793j & 255;
                int i5 = w0.d.f17791h;
                if (i5 == 65536) {
                    iArr[4] = 1;
                } else if (i5 == 65537) {
                    iArr[4] = 2;
                } else if (i5 == 65538) {
                    iArr[4] = 3;
                } else if (i5 == 0) {
                    iArr[4] = 17;
                } else if (i5 == 1) {
                    iArr[4] = 18;
                }
                iArr[5] = i3 & 255;
                iArr[6] = (i3 >> 8) & 255;
                iArr[7] = (i4 % 6) + 1;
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
                int i6 = o0.e.C;
                iArr[4] = (i6 >> 8) & 255;
                iArr[5] = i6 & 255;
                iArr[6] = 0;
                int i7 = o0.e.f16789r;
                iArr[7] = i7 / BatchedScanSettings.MAX_INTERVAL_SEC;
                iArr[8] = (i7 % BatchedScanSettings.MAX_INTERVAL_SEC) / 60;
                iArr[9] = i7 % 60;
                break;
            case 8:
            case 9:
                int i8 = u0.b.v3;
                iArr[4] = (i8 >> 8) & 255;
                iArr[5] = i8 & 255;
                iArr[6] = 0;
                int i9 = u0.b.w3;
                iArr[7] = i9 / BatchedScanSettings.MAX_INTERVAL_SEC;
                iArr[8] = (i9 % BatchedScanSettings.MAX_INTERVAL_SEC) / 60;
                iArr[9] = i9 % 60;
                break;
        }
        int[] iArr2 = new int[11];
        iArr2[0] = 227;
        while (i2 < 10) {
            int i10 = i2 + 1;
            iArr2[i10] = iArr[i2];
            i2 = i10;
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

    public final void init() {
        o1.f<h> fVar = f14637z;
        fVar.f(1, new h(1, 100));
        fVar.f(2, new h(2, 100));
    }
}
