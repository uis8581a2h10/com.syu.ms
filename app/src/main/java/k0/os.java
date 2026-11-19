package k0;

import android.os.SystemProperties;
import android.text.Spanned;

/* JADX INFO: loaded from: classes2.dex */
public class os extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8810c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f8811d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{5, 12}, new int[]{6, 6}, new int[]{7, 54}, new int[]{8, 29}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8812e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8813f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8814g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8815h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8816i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f8817j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8818k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f8819l = new a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8820m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Runnable f8821n = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(os.this.f8821n);
            os.this.f8818k = 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            os osVar = os.this;
            int i2 = osVar.f8818k - 1;
            osVar.f8818k = i2;
            if (i2 <= 0) {
                l0.b0.p0(osVar.f8821n);
                os.this.f8818k = 6;
            } else {
                z.k.s(227, 129, 1, u0.b.f17301a0);
                if (u0.b.f17301a0 == 1) {
                    z.k.s(227, 144, 1, 48);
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
        u0.c.f17381m.a(this.f8819l, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8832i = 0;
        otVar.f8835l = 0;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
        otVar.f8838o = 0;
        otVar.f8831h = 0;
        otVar.f8839p = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 1) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f8810c = b3 & 255;
            int i4 = 0;
            while (true) {
                iArr = this.f8811d;
                if (i4 >= iArr.length) {
                    break;
                }
                int i5 = this.f8810c;
                if (i5 == iArr[i4][0]) {
                    if (i5 == 0) {
                        break;
                    }
                    this.f8809b = i4;
                    break;
                }
                i4++;
            }
            int i6 = b4 & 255;
            if (i6 != 0) {
                if (i4 < iArr.length) {
                    l0.b0.l0(iArr[i4][1], 0);
                    return;
                }
                return;
            } else {
                if (i6 == 0) {
                    int i7 = this.f8809b;
                    if (i7 < iArr.length && i7 != 255) {
                        l0.b0.l0(iArr[i7][1], 1);
                    }
                    this.f8809b = 255;
                }
                return;
            }
        }
        if (b2 != 36) {
            if (b2 == 38) {
                st.m(bArr[i2 + 3], bArr[i2 + 2], 32768, true, 399);
                return;
            }
            switch (b2) {
                case 48:
                    st.M(new String(bArr, i2 + 2, i3 - 2));
                    break;
                case 49:
                    st.z0(98, bArr[i2 + 2] & 255);
                    int i8 = i2 + 3;
                    st.z0(99, (bArr[i8] >> 2) & 1);
                    st.z0(100, (bArr[i8] >> 1) & 1);
                    st.z0(101, (bArr[i8] >> 0) & 1);
                    st.z0(102, (bArr[i2 + 4] >> 0) & 255);
                    st.z0(103, (bArr[i2 + 7] & 255) | ((bArr[i2 + 6] << 8) & 65280));
                    st.z0(104, (255 & bArr[i2 + 10]) | (65280 & (bArr[i2 + 9] << 8)) | ((bArr[i2 + 8] << 16) & Spanned.SPAN_PRIORITY));
                    int i9 = i2 + 5;
                    int i10 = (bArr[i9] >> 6) & 1;
                    this.f8817j = i10;
                    int i11 = (bArr[i9] >> 5) & 1;
                    this.f8816i = i11;
                    int i12 = ((i10 << 3) & 8) | ((i11 << 4) & 16) | ((this.f8813f << 5) & 32) | ((this.f8815h << 6) & 64) | ((this.f8814g << 7) & 128);
                    this.f8812e = i12;
                    o1.x.C(pt.f9201f, 1049, new int[]{11, i12}, null, null);
                    l0.c0.a((bArr[i9] >> 6) & 1, (bArr[i9] >> 5) & 1, 0);
                    break;
                case 50:
                    st.z0(105, bArr[i2 + 2] & 255);
                    st.z0(106, (65280 & (bArr[i2 + 3] << 8)) | (bArr[i2 + 4] & 255));
                    st.z0(107, bArr[i2 + 5] & 255);
                    break;
            }
        }
        int i13 = bArr[i2 + 2] & 255;
        if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
            st.z0(2, (i13 >> 6) & 1);
            st.z0(1, (i13 >> 7) & 1);
        } else {
            st.z0(2, (i13 >> 7) & 1);
            st.z0(1, (i13 >> 6) & 1);
        }
        st.z0(4, (i13 >> 5) & 1);
        st.z0(3, (i13 >> 4) & 1);
        st.z0(5, (i13 >> 3) & 1);
        int i14 = i2 + 3;
        int i15 = (bArr[i14] >> 7) & 1;
        this.f8813f = i15;
        int i16 = (bArr[i14] >> 5) & 1;
        this.f8814g = i16;
        int i17 = (bArr[i14] >> 6) & 1;
        this.f8815h = i17;
        int i18 = ((this.f8817j << 3) & 8) | ((this.f8816i << 4) & 16) | ((i15 << 5) & 32) | ((i17 << 6) & 64) | ((i16 << 7) & 128);
        this.f8812e = i18;
        o1.x[] xVarArr = pt.f9201f;
        o1.x.C(xVarArr, 1049, new int[]{11, i18}, null, null);
        st.z0(108, (bArr[i14] >> 0) & 7);
        switch ((bArr[i14] >> 0) & 7) {
            case 1:
                o1.x.C(xVarArr, 1049, new int[]{4, 4}, null, null);
                break;
            case 2:
                o1.x.C(xVarArr, 1049, new int[]{4, 3}, null, null);
                break;
            case 3:
                o1.x.C(xVarArr, 1049, new int[]{4, 2}, null, null);
                break;
            case 4:
                o1.x.C(xVarArr, 1049, new int[]{4, 1}, null, null);
                break;
            case 5:
                o1.x.C(xVarArr, 1049, new int[]{4, 15}, null, null);
                break;
            case 6:
                o1.x.C(xVarArr, 1049, new int[]{4, 16}, null, null);
                break;
            default:
                o1.x.C(xVarArr, 1049, new int[]{4, 0}, null, null);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f8819l);
        l0.b0.p0(this.f8821n);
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
        if (i2 != 0) {
            return;
        }
        z.k.s(227, 144, 1, iArr[0]);
    }
}
