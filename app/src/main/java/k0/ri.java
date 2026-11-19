package k0;

import android.os.SystemProperties;
import android.provider.CalendarContract;

/* JADX INFO: loaded from: classes2.dex */
public class ri extends nt {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static int f9853p = 10;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int f9854q = 10;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static int f9855r = 10;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f9856s = 10;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f9857t = 10;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static int f9858u = 10;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9860c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9859b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9861d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[][] f9862e = {new int[]{1, 25}, new int[]{2, 3}, new int[]{3, 4}, new int[]{4, 2}, new int[]{5, 7}, new int[]{6, 8}, new int[]{7, 5}, new int[]{8, 1}, new int[]{9, 18}, new int[]{10, 25}, new int[]{11, 6}, new int[]{12, 13}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public o1.g0 f9863f = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f9864g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f9865h = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f9866i = 3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f9867j = 4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f9868k = 5;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f9869l = 6;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9870m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Runnable f9871n = new a();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f9872o = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(ri.this.f9872o);
            ri.this.f9870m = 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ri riVar = ri.this;
            int i2 = riVar.f9870m - 1;
            riVar.f9870m = i2;
            if (i2 <= 0) {
                l0.b0.p0(riVar.f9872o);
                ri.this.f9870m = 5;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (pt.f9195c == 236 && u0.b.f17301a0 == 1) {
                ri riVar2 = ri.this;
                riVar2.c3(riVar2.f9863f.b(1, 10), ri.this.f9863f.b(2, 10), ri.this.f9863f.b(3, 10), ri.this.f9863f.b(4, 10), ri.this.f9863f.b(5, 10), ri.this.f9863f.b(6, 10), 0);
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        int i2 = pt.f9195c;
        if (i2 == 235) {
            this.f8513a.f8824a = null;
        } else if (i2 == 236) {
            this.f8513a.f8824a = new String[]{"com.syu.canbus"};
        }
        this.f9863f.a();
        ot otVar = this.f8513a;
        otVar.f8828e = 0;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8832i = 0;
        otVar.f8839p = 0;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
        u0.c.f17381m.a(this.f9871n, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 != 4) {
            if (b2 != 5) {
                if (b2 != 113) {
                    return;
                }
                st.M(new String(bArr, i2 + 2, i3 - 2));
                return;
            }
            int i4 = i2 + 2;
            st.z0(10, (bArr[i4] >> 7) & 1);
            st.z0(11, (bArr[i4] >> 6) & 1);
            st.z0(13, (bArr[i4] >> 4) & 1);
            st.z0(12, (bArr[i4] >> 2) & 3);
            st.z0(65, (bArr[i4] >> 0) & 1);
            int i5 = i2 + 3;
            st.z0(14, 3 & (bArr[i5] >> 6));
            st.z0(21, (bArr[i5] >> 0) & 15);
            int i6 = i2 + 4;
            st.z0(18, (bArr[i6] >> 6) & 1);
            st.z0(19, (bArr[i6] >> 4) & 1);
            st.z0(20, (bArr[i6] >> 5) & 1);
            int i7 = i2 + 5;
            int i8 = bArr[i7] & 255;
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                i8 = bArr[i2 + 6] & 255;
            }
            if (i8 == 0) {
                st.z0(27, -2);
            } else if (i8 == 127) {
                st.z0(27, -3);
            } else if (i8 == 255) {
                st.z0(27, -1);
            } else {
                st.z0(27, i8);
            }
            int i9 = bArr[i2 + 6] & 255;
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                i9 = bArr[i7] & 255;
            }
            if (i9 == 0) {
                st.z0(28, -2);
            } else if (i9 == 127) {
                st.z0(28, -3);
            } else if (i9 == 255) {
                st.z0(28, -1);
            } else {
                st.z0(28, i9);
            }
            int i10 = bArr[i2 + 9] & 255;
            if (i10 > 125) {
                u0.d.B3(0);
                return;
            } else {
                u0.d.B3(SystemProperties.getInt("persist.fyt.temperature", 0) == 0 ? (i10 * 10) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR : (((i10 * 18) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR) | 268435456) & (-1));
                return;
            }
        }
        byte b3 = bArr[i2 + 2];
        byte b4 = bArr[i2 + 3];
        this.f9861d = b3 & 255;
        int i11 = 0;
        while (true) {
            iArr = this.f9862e;
            if (i11 >= iArr.length) {
                break;
            }
            int i12 = this.f9861d;
            if (i12 == iArr[i11][0]) {
                if (i12 == 0) {
                    break;
                }
                this.f9860c = i11;
                break;
            }
            i11++;
        }
        int i13 = this.f9861d;
        if (i13 == 5) {
            for (int i14 = 0; i14 < (b4 & 255); i14++) {
                l0.b0.l0(8, 0);
            }
            l0.b0.l0(8, 1);
            return;
        }
        if (i13 == 6) {
            for (int i15 = 0; i15 < (b4 & 255); i15++) {
                l0.b0.l0(7, 0);
            }
            l0.b0.l0(7, 1);
            return;
        }
        if (i13 != 9) {
            if ((b4 & 255) != 0) {
                if (i11 < iArr.length) {
                    l0.b0.l0(iArr[i11][1], 0);
                    return;
                }
                return;
            } else {
                int i16 = this.f9860c;
                if (i16 < iArr.length && i16 != 255) {
                    l0.b0.l0(iArr[i16][1], 1);
                }
                this.f9860c = 255;
                return;
            }
        }
        if ((b4 & 255) == 1) {
            int i17 = h0.c.E;
            if (i17 == 3 || i17 == 5) {
                l0.b0.l0(26, 0);
                l0.b0.l0(26, 1);
            } else {
                l0.b0.l0(18, 0);
                l0.b0.l0(18, 1);
            }
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f9863f.j();
        u0.c.f17381m.d(this.f9871n);
        l0.b0.p0(this.f9872o);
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
        if (i2 != 0) {
            return;
        }
        c3(iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], iArr[6]);
    }

    public final void c3(int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        f9853p = i2;
        f9854q = i3;
        f9855r = i4;
        f9856s = i5;
        f9857t = i6;
        f9858u = i7;
        st.z0(98, i2);
        st.z0(99, f9854q);
        st.z0(100, f9855r);
        st.z0(101, f9856s);
        st.z0(102, f9857t);
        st.z0(103, f9858u);
        z.k.s(227, 147, 7, f9853p, f9854q, f9855r, f9856s, f9857t, f9858u, i8);
        int iB = this.f9863f.b(1, 0);
        int i9 = f9853p;
        if (iB != i9) {
            this.f9863f.g(1, i9);
        }
        int iB2 = this.f9863f.b(2, 0);
        int i10 = f9854q;
        if (iB2 != i10) {
            this.f9863f.g(2, i10);
        }
        int iB3 = this.f9863f.b(3, 0);
        int i11 = f9855r;
        if (iB3 != i11) {
            this.f9863f.g(3, i11);
        }
        int iB4 = this.f9863f.b(4, 0);
        int i12 = f9856s;
        if (iB4 != i12) {
            this.f9863f.g(4, i12);
        }
        int iB5 = this.f9863f.b(5, 0);
        int i13 = f9857t;
        if (iB5 != i13) {
            this.f9863f.g(5, i13);
        }
        int iB6 = this.f9863f.b(6, 0);
        int i14 = f9858u;
        if (iB6 != i14) {
            this.f9863f.g(6, i14);
        }
    }
}
