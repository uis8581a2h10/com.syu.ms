package k0;

import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class l9 extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7507c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f7508d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 12}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 18}, new int[]{10, 26}, new int[]{18, 16}, new int[]{19, 12}, new int[]{20, 25}, new int[]{21, 6}, new int[]{22, 16}, new int[]{27, 0}, new int[]{32, 49}, new int[]{33, 40}, new int[]{34, 41}, new int[]{35, 42}, new int[]{36, 43}, new int[]{37, 44}, new int[]{38, 45}, new int[]{39, 46}, new int[]{40, 47}, new int[]{41, 48}, new int[]{49, 5}, new int[]{50, 1}, new int[]{51, 5}, new int[]{52, 1}, new int[]{53, 58}, new int[]{54, 18}, new int[]{55, 62}, new int[]{56, 6}, new int[]{57, 24}, new int[]{58, 54}, new int[]{59, 0}, new int[]{60, 67}, new int[]{61, 68}, new int[]{62, 21}, new int[]{63, 25}, new int[]{64, 38}, new int[]{65, 8}, new int[]{66, 7}, new int[]{67, 30}, new int[]{68, 31}, new int[]{69, 6}, new int[]{70, 5}, new int[]{71, 2}, new int[]{72, 16}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f7509e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f7510f = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f7511g = new c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte f7512h = 8;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f7513i = new d();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f7514j = new e();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.L();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z.k.s(227, 132, 2, 1, 1);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17342o == 1 || o1.u.S("com.syu.fourcamera2") || SystemProperties.getInt("persist.lsec.fourcamera2.show", 0) != 0) {
                z.k.s(227, 144, 4, 41, 0, 0, 0);
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(l9.this.f7514j);
            l9.this.f7512h = (byte) 8;
            int i2 = pt.f9195c;
            if (i2 != 1 && i2 != 3 && i2 != 5 && i2 != 7 && i2 != 20) {
                switch (i2) {
                }
            }
            z.k.s(227, 132, 2, 2, 0);
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l9 l9Var = l9.this;
            byte b2 = (byte) (l9Var.f7512h - 1);
            l9Var.f7512h = b2;
            if (b2 <= 0) {
                l0.b0.p0(l9Var.f7514j);
                l9.this.f7512h = (byte) 9;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 != 1) {
                z.k.s(227, 132, 2, 2, 0);
                return;
            }
            z.k.s(227, 144, 4, 48, 0, 0, 0);
            int i2 = pt.f9195c;
            if (i2 != 1 && i2 != 3 && i2 != 5 && i2 != 7 && i2 != 20) {
                switch (i2) {
                }
                return;
            }
            if (l9.this.f7512h <= 3) {
                z.k.s(227, 132, 2, 2, 24);
            } else {
                z.k.s(227, 132, 2, 2, 0);
            }
        }
    }

    @Override // k0.nt
    public int[] K2() {
        return new int[]{8, 8};
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004e  */
    @Override // k0.nt
    public void S2() {
        w0.e.f17810a.a(this.f7509e, 1);
        u0.c.f17369a.a(this.f7509e, 1);
        l0.b0.b(this.f7509e);
        st.y(this.f7511g);
        u0.c.f17381m.a(this.f7513i, 1);
        ot otVar = this.f8513a;
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8832i = 0;
        otVar.f8830g = 0;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
        int i2 = pt.f9195c;
        if (i2 != 1 && i2 != 3 && i2 != 5 && i2 != 7 && i2 != 20) {
            switch (i2) {
                case 9:
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                    l0.b0.b(this.f7510f);
                    break;
                case 10:
                case 11:
                case 12:
                    otVar.f8832i = 1;
                    l0.b0.b(this.f7510f);
                    break;
            }
        } else {
            l0.b0.b(this.f7510f);
        }
        switch (pt.f9195c) {
            case 0:
            case 1:
            case 3:
            case 4:
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
                this.f8513a.f8824a = new String[]{"com.syu.canbus"};
                break;
            case 2:
            case 6:
            default:
                this.f8513a.f8824a = null;
                break;
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 23) {
            st.z0(99, bArr[i2 + 2] & 255);
            st.z0(100, bArr[i2 + 3] & 255);
            st.z0(101, bArr[i2 + 4] & 255);
            st.z0(102, bArr[i2 + 5] & 255);
            st.z0(103, bArr[i2 + 6] & 255);
            st.z0(104, bArr[i2 + 7] & 255);
            st.z0(105, bArr[i2 + 8] & 255);
        }
        if (b2 == 32) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f7507c = b3 & 255;
            int i4 = 0;
            while (true) {
                iArr = this.f7508d;
                if (i4 >= iArr.length) {
                    break;
                }
                int i5 = this.f7507c;
                if (i5 == iArr[i4][0]) {
                    if (i5 == 0) {
                        break;
                    }
                    this.f7506b = i4;
                    break;
                }
                i4++;
            }
            switch (this.f7507c) {
                case 65:
                    for (int i6 = 0; i6 < (b4 & 255); i6++) {
                        l0.b0.l0(8, 0);
                    }
                    l0.b0.l0(8, 1);
                    break;
                case 66:
                    for (int i7 = 0; i7 < (b4 & 255); i7++) {
                        l0.b0.l0(7, 0);
                    }
                    l0.b0.l0(7, 1);
                    break;
                case 67:
                    for (int i8 = 0; i8 < (b4 & 255); i8++) {
                        l0.b0.l0(30, 0);
                    }
                    l0.b0.l0(30, 1);
                    break;
                case 68:
                    for (int i9 = 0; i9 < (b4 & 255); i9++) {
                        l0.b0.l0(31, 0);
                    }
                    l0.b0.l0(31, 1);
                    break;
                default:
                    int i10 = b4 & 255;
                    if (i10 == 1) {
                        if (i4 < iArr.length) {
                            l0.b0.l0(iArr[i4][1], 0);
                        }
                    } else if (i10 == 0) {
                        int i11 = this.f7506b;
                        if (i11 < iArr.length && i11 != 255) {
                            l0.b0.l0(iArr[i11][1], 1);
                        }
                        this.f7506b = 255;
                    }
                    break;
            }
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 40) {
            int i12 = i2 + 2;
            st.z0(29, (bArr[i12] >> 4) & 15);
            st.z0(30, (bArr[i12] >> 0) & 15);
            int i13 = i2 + 3;
            st.z0(66, (bArr[i13] >> 7) & 1);
            st.z0(106, (bArr[i13] >> 6) & 1);
            st.z0(107, (bArr[i13] >> 5) & 1);
            st.z0(108, (bArr[i13] >> 4) & 1);
            return;
        }
        if (b2 == 41) {
            st.i(bArr[i2 + 2], bArr[i2 + 3], false, 1000);
            return;
        }
        if (b2 == 64) {
            if ((bArr[i2 + 2] & 255) != 64) {
                return;
            }
            st.z0(98, (bArr[i2 + 5] >> 1) & 1);
            return;
        }
        if (b2 == 65) {
            int i14 = i2 + 2;
            l0.c0.a((bArr[i14] >> 6) & 1, (bArr[i14] >> 7) & 1, 0);
            return;
        }
        switch (b2) {
            case 34:
                u0.d.R2(l0.c0.k1(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.m1(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.m1(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.k1(bArr[i2 + 5] & 255));
                break;
            case 35:
                int i15 = i2 + 2;
                int i16 = bArr[i15] & 255;
                int i17 = i2 + 3;
                int i18 = bArr[i17] & 255;
                int i19 = i2 + 4;
                int i20 = bArr[i19] & 255;
                int i21 = i2 + 5;
                int i22 = bArr[i21] & 255;
                if (l0.c0.f13057g != i16 || l0.c0.f13058h != i18 || l0.c0.f13059i != i20 || l0.c0.f13060j != i22) {
                    l0.c0.f13057g = i16;
                    l0.c0.f13058h = i18;
                    l0.c0.f13059i = i20;
                    l0.c0.f13060j = i22;
                    if (u0.b.f17342o == 0) {
                        u0.d.C2(1);
                        l0.c0.f13061k = 4;
                        l0.b0.b(l0.c0.f13062l);
                    }
                }
                u0.d.D2(l0.c0.k1(bArr[i15] & 255));
                u0.d.E2(l0.c0.m1(bArr[i17] & 255));
                u0.d.F2(l0.c0.m1(bArr[i19] & 255));
                u0.d.G2(l0.c0.k1(bArr[i21] & 255));
                break;
            case 36:
                byte b5 = bArr[i2 + 2];
                if ((b5 & 1) != 0) {
                    if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                        st.z0(1, (b5 >> 7) & 1);
                        st.z0(2, (b5 >> 6) & 1);
                    } else {
                        st.z0(1, (b5 >> 6) & 1);
                        st.z0(2, (b5 >> 7) & 1);
                    }
                    st.z0(3, (b5 >> 4) & 1);
                    st.z0(4, (b5 >> 5) & 1);
                    st.z0(5, (b5 >> 3) & 1);
                }
                switch (pt.f9191a) {
                    case 524575:
                    case 590111:
                    case 655647:
                    case 721183:
                    case 786719:
                    case 852255:
                    case 917791:
                    case 983327:
                    case 1048863:
                    case 1114399:
                    case 1179935:
                        int i23 = i2 + 3;
                        l0.c0.a((bArr[i23] >> 6) & 1, (bArr[i23] >> 7) & 1, 0);
                        break;
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        w0.e.f17810a.d(this.f7509e);
        u0.c.f17369a.d(this.f7509e);
        l0.b0.p0(this.f7509e);
        st.p0(this.f7511g);
        u0.c.f17381m.d(this.f7513i);
        l0.b0.p0(this.f7514j);
        l0.b0.p0(this.f7510f);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 109) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, -58, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                return;
            }
            z.k.s(227, -123, 1, iArr[0]);
        } else if (iArr[0] == 8) {
            z.k.s(227, -124, 2, 8, 170);
        } else {
            z.k.s(227, -124, 2, iArr[0], iArr[1]);
        }
    }
}
