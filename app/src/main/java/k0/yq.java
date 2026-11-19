package k0;

import android.net.ProxyProperties;
import android.net.wifi.BatchedScanSettings;
import android.os.SystemProperties;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class yq extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12691b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12694e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12692c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f12693d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 18}, new int[]{10, 26}, new int[]{11, 6}, new int[]{12, 29}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12695f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[][] f12696g = {new int[]{1, 0}, new int[]{3, 9}, new int[]{4, 2}, new int[]{5, 21}, new int[]{6, 3}, new int[]{7, 4}, new int[]{8, 55}, new int[]{9, 12}, new int[]{10, 1}, new int[]{11, 38}, new int[]{12, 6}, new int[]{13, 18}, new int[]{14, 13}, new int[]{16, 7}, new int[]{17, 8}, new int[]{18, 31}, new int[]{19, 30}, new int[]{44, 16}};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12697h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f12698i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f12699j = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f12700k = new a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f12701l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f12702m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f12703n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f12704o = new b();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f12705p = new c();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f12706q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f12707r = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f12708s = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Runnable f12709t = new d();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Runnable f12710u = new e();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Runnable f12711v = new f();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f12712w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Runnable f12713x = new g();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Runnable f12714y = new h();

    public class a implements Runnable {
        public a() {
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
            if (yq.this.f12697h != i2) {
                yq.this.f12697h = i2;
                z2 = true;
            } else {
                z2 = false;
            }
            if (yq.this.f12699j.equals(h0.c.f2498h)) {
                z3 = z2;
            } else {
                yq.this.f12699j = h0.c.f2498h;
                if (yq.this.f12699j == null) {
                    yq.this.f12699j = ProxyProperties.LOCAL_EXCL_LIST;
                    z3 = z2;
                }
            }
            if (z3) {
                yq yqVar = yq.this;
                yqVar.u3(yqVar.f12697h, yq.this.f12699j);
                if (yq.this.f12698i != z4) {
                    yq.this.f12698i = z4;
                    yq.this.f12697h = 0;
                }
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            boolean zIs24HourFormat = DateFormat.is24HourFormat(App.c());
            if (yq.this.f12701l == time.hour && yq.this.f12702m == time.minute && yq.this.f12703n == zIs24HourFormat) {
                return;
            }
            z.k.s(227, -56, 3, time.minute, time.hour, zIs24HourFormat ? 1 : 0);
            yq.this.f12701l = time.hour;
            yq.this.f12702m = time.minute;
            yq.this.f12703n = zIs24HourFormat ? 1 : 0;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            yq.this.t3((byte) 112, u0.b.l3);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2;
            yq yqVar = yq.this;
            int i3 = yqVar.f12706q + 1;
            yqVar.f12706q = i3;
            if (i3 % 2 == 1 && ((i2 = u0.b.D) == 9 || i2 == 8 || i2 == 3)) {
                String str = u0.b.l3;
                if (str != null && !yqVar.f12707r.equals(str)) {
                    yq.this.t3((byte) 112, u0.b.l3);
                    yq.this.f12707r = u0.b.l3;
                }
                String str2 = u0.b.m3;
                if (str2 != null && !yq.this.f12708s.equals(str2)) {
                    yq.this.t3((byte) 113, u0.b.m3);
                    yq.this.f12708s = u0.b.m3;
                }
            }
            yq yqVar2 = yq.this;
            if (yqVar2.f12706q > 2) {
                yqVar2.f12706q = 0;
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            yq.this.a3();
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            yq.this.c3();
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(yq.this.f12714y);
            yq.this.f12712w = 5;
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            yq yqVar = yq.this;
            int i2 = yqVar.f12712w - 1;
            yqVar.f12712w = i2;
            if (i2 <= 0) {
                l0.b0.p0(yqVar.f12714y);
                yq.this.f12712w = 5;
            } else {
                z.k.s(227, 129, 1, u0.b.f17301a0);
                if (u0.b.f17301a0 == 1) {
                    z.k.s(227, 144, 2, 23, 0);
                }
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(this.f12713x, 1);
        st.A(this.f12710u);
        y0.g.f18089d.a(this.f12711v, 1);
        y0.g.f18090e.a(this.f12711v, 1);
        w0.e.f17810a.a(this.f12710u, 1);
        w0.e.f17814e.a(this.f12710u, 1);
        u0.c.f17369a.a(this.f12710u, 1);
        st.A(this.f12709t);
        st.A(this.f12704o);
        u0.c.f17383o.a(this.f12705p, 1);
        h0.d.f2525c.a(this.f12700k, 1);
        h0.d.f2523a.a(this.f12700k, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        otVar.f8832i = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int[][] iArr2;
        byte b2 = bArr[i2];
        if (b2 == 23) {
            st.z0(7, bArr[i2 + 2] & 255);
            st.z0(8, bArr[i2 + 3] & 255);
            st.z0(9, bArr[i2 + 4] & 255);
            st.z0(10, bArr[i2 + 5] & 255);
            st.z0(11, bArr[i2 + 6] & 255);
            st.z0(12, bArr[i2 + 7] & 255);
            st.z0(13, bArr[i2 + 8] & 255);
            st.z0(14, bArr[i2 + 9] & 255);
            st.z0(15, bArr[i2 + 10] & 255);
            st.z0(16, bArr[i2 + 11] & 255);
            st.z0(17, bArr[i2 + 12] & 255);
            st.z0(18, bArr[i2 + 13] & 255);
            st.z0(19, bArr[i2 + 14] & 255);
            st.z0(20, bArr[i2 + 15] & 255);
            return;
        }
        if (b2 == 32) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f12692c = b3 & 255;
            int i4 = 0;
            while (true) {
                iArr = this.f12693d;
                if (i4 >= iArr.length) {
                    break;
                }
                int i5 = this.f12692c;
                if (i5 == iArr[i4][0]) {
                    if (i5 == 0) {
                        break;
                    }
                    this.f12691b = i4;
                    break;
                }
                i4++;
            }
            int i6 = b4 & 255;
            if (i6 == 1) {
                if (i4 < iArr.length) {
                    l0.b0.l0(iArr[i4][1], 0);
                    return;
                }
                return;
            } else {
                if (i6 == 0) {
                    int i7 = this.f12691b;
                    if (i7 < iArr.length && i7 != 255) {
                        l0.b0.l0(iArr[i7][1], 1);
                    }
                    this.f12691b = 255;
                    return;
                }
                return;
            }
        }
        if (b2 == 36) {
            byte b5 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b5 >> 7) & 1);
                st.z0(2, (b5 >> 6) & 1);
            } else {
                st.z0(1, (b5 >> 6) & 1);
                st.z0(2, (b5 >> 7) & 1);
            }
            st.z0(4, (b5 >> 5) & 1);
            st.z0(3, (b5 >> 4) & 1);
            st.z0(5, (b5 >> 3) & 1);
            st.z0(0, (b5 >> 2) & 1);
            return;
        }
        if (b2 != 80) {
            if (b2 == 125) {
                if ((bArr[i2 + 2] & 255) != 1) {
                    return;
                }
                int i8 = i2 + 3;
                l0.c0.a((bArr[i8] >> 3) & 1, (bArr[i8] >> 4) & 1, 0);
                o1.x.C(pt.f9201f, 1049, new int[]{11, bArr[i8] & 255}, null, null);
                return;
            }
            if (b2 == 48) {
                st.M(new String(bArr, i2 + 2, i3 - 2));
                return;
            } else {
                if (b2 != 49) {
                    return;
                }
                st.m(bArr[i2 + 3], bArr[i2 + 2], 7680, true, 4864);
                return;
            }
        }
        byte b6 = bArr[i2 + 2];
        byte b7 = bArr[i2 + 3];
        this.f12695f = b6 & 255;
        int i9 = 0;
        while (true) {
            iArr2 = this.f12696g;
            if (i9 >= iArr2.length) {
                break;
            }
            int i10 = this.f12695f;
            if (i10 == iArr2[i9][0]) {
                if (i10 == 0) {
                    break;
                }
                this.f12694e = i9;
                break;
            }
            i9++;
        }
        int i11 = b7 & 255;
        if (i11 == 1) {
            if (i9 < iArr2.length) {
                l0.b0.l0(iArr2[i9][1], 0);
            }
        } else if (i11 == 0) {
            int i12 = this.f12694e;
            if (i12 < iArr2.length && i12 != 255) {
                l0.b0.l0(iArr2[i12][1], 1);
            }
            this.f12694e = 255;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f12713x);
        l0.b0.p0(this.f12714y);
        st.r0(this.f12710u);
        y0.g.f18089d.d(this.f12711v);
        y0.g.f18090e.d(this.f12711v);
        w0.e.f17810a.d(this.f12710u);
        w0.e.f17814e.d(this.f12710u);
        u0.c.f17369a.d(this.f12710u);
        st.r0(this.f12709t);
        st.r0(this.f12704o);
        u0.c.f17383o.d(this.f12705p);
        h0.d.f2525c.d(this.f12700k);
        h0.d.f2523a.d(this.f12700k);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 21) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 132, 2, iArr[0], iArr[1]);
        } else {
            if (i2 != 1) {
                return;
            }
            z.k.s(227, 144, 2, iArr[0], iArr[1]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x006b  */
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
            } else if (i6 == 0) {
                iArr[4] = 17;
            } else if (i6 == 1) {
                iArr[4] = 18;
            }
            iArr[5] = i4 & 255;
            iArr[6] = (i4 >> 8) & 255;
            int i7 = i5 % 6;
            if (i7 != 0 || i5 == 0) {
                iArr[7] = i7;
            } else {
                iArr[7] = 6;
            }
            iArr[8] = 0;
            iArr[9] = 0;
        } else if (i3 == 3) {
            int i8 = u0.b.u3;
            iArr[4] = i8 & 255;
            iArr[5] = (i8 >> 8) & 255;
            int i9 = u0.b.v3;
            iArr[6] = i9 & 255;
            iArr[7] = (i9 >> 8) & 255;
            int i10 = u0.b.w3;
            iArr[8] = i10 / 60;
            iArr[9] = i10 % 60;
        } else if (i3 != 4) {
            if (i3 == 8 || i3 == 9) {
                int i11 = u0.b.u3;
                iArr[4] = i11 & 255;
                iArr[5] = (i11 >> 8) & 255;
                int i12 = u0.b.v3;
                iArr[6] = i12 & 255;
                iArr[7] = (i12 >> 8) & 255;
                int i13 = u0.b.w3;
                iArr[8] = i13 / 60;
                iArr[9] = i13 % 60;
            }
        } else if (o0.e.H == 1) {
            iArr[4] = 0;
            iArr[5] = o0.e.B & 255;
            iArr[6] = o0.e.C & 255;
            int i14 = o0.e.f16789r;
            iArr[7] = i14 / BatchedScanSettings.MAX_INTERVAL_SEC;
            iArr[8] = (i14 % BatchedScanSettings.MAX_INTERVAL_SEC) / 60;
            iArr[9] = i14 % 60;
        } else {
            int i15 = o0.e.C;
            iArr[4] = i15 & 255;
            iArr[5] = (i15 >> 8) & 255;
            int i16 = o0.e.B;
            iArr[6] = i16 & 255;
            iArr[7] = (i16 >> 8) & 255;
            int i17 = o0.e.f16789r;
            iArr[8] = i17 / 60;
            iArr[9] = i17 % 60;
        }
        int[] iArr2 = new int[11];
        iArr2[0] = 227;
        while (i2 < 10) {
            int i18 = i2 + 1;
            iArr2[i18] = iArr[i2];
            i2 = i18;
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
                iArr[3] = 16;
                break;
            case 4:
                int i2 = o0.e.H;
                if (i2 == 1) {
                    iArr[2] = 2;
                    iArr[3] = 16;
                } else if (i2 == 2) {
                    iArr[2] = 9;
                    iArr[3] = 16;
                } else if (i2 == 3) {
                    iArr[2] = 9;
                    iArr[3] = 16;
                }
                break;
            case 5:
                iArr[2] = 7;
                iArr[3] = 48;
                break;
            case 6:
                iArr[2] = 3;
                iArr[3] = 48;
                break;
            case 7:
                iArr[2] = 6;
                iArr[3] = 18;
                break;
            case 8:
            case 9:
            case 10:
                iArr[2] = 8;
                iArr[3] = 255;
                break;
            default:
                int i3 = u0.b.f17301a0;
                if (i3 == 0) {
                    iArr[2] = 0;
                    iArr[3] = 0;
                } else if (i3 == 1) {
                    iArr[2] = 7;
                    iArr[3] = 48;
                }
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

    public final void t3(byte b2, String str) {
        if (str == null) {
            return;
        }
        int length = str.length();
        int i2 = length << 1;
        byte[] bArr = new byte[i2];
        for (int i3 = 0; i3 < length; i3++) {
            int iCodePointAt = str.codePointAt(i3);
            int i4 = i3 << 1;
            bArr[i4 + 1] = (byte) ((iCodePointAt >> 8) & 255);
            bArr[i4] = (byte) (iCodePointAt & 255);
        }
        int[] iArr = new int[(i2 & 255) + 4];
        iArr[0] = -29;
        iArr[1] = b2;
        iArr[2] = (byte) (i2 + 1);
        iArr[3] = 17;
        for (int i5 = 0; i5 < i2; i5++) {
            iArr[4 + i5] = bArr[i5];
        }
        z.k.s(iArr);
    }

    public final void u3(int i2, String str) {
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
        if (i2 == 1) {
            for (int i3 = 0; i3 < str.length(); i3++) {
                iArr[5 + i3] = (byte) charArray[i3];
            }
        }
        z.k.s(iArr);
    }
}
