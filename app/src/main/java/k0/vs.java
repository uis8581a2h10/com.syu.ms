package k0;

import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class vs extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11519c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f11520d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{8, 13}, new int[]{21, 6}, new int[]{22, 29}, new int[]{136, 2}, new int[]{182, 12}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11521e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f11522f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f11523g = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            vs vsVar = vs.this;
            vsVar.f11521e = 10;
            l0.b0.b(vsVar.f11523g);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            vs vsVar = vs.this;
            int i2 = vsVar.f11521e - 1;
            vsVar.f11521e = i2;
            if (i2 <= 0) {
                l0.b0.p0(vsVar.f11523g);
                vs.this.f11521e = 10;
            } else if (i2 <= 5) {
                int i3 = u0.b.f17301a0;
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8832i = 0;
        otVar.f8835l = 1;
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
        if (b2 != 32) {
            if (b2 == 36) {
                int i4 = bArr[i2 + 2] & 255;
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(2, (i4 >> 6) & 1);
                    st.z0(1, (i4 >> 7) & 1);
                } else {
                    st.z0(2, (i4 >> 7) & 1);
                    st.z0(1, (i4 >> 6) & 1);
                }
                st.z0(4, (i4 >> 5) & 1);
                st.z0(3, (i4 >> 4) & 1);
                return;
            }
            if (b2 == 41) {
                st.k(bArr[i2 + 2], bArr[i2 + 3], false, 380);
                return;
            }
            if (b2 == 48) {
                st.M(new String(bArr, i2 + 2, i3 - 2));
                return;
            } else {
                if (b2 != 82) {
                    return;
                }
                int i5 = i2 + 2;
                l0.c0.a((bArr[i5] >> 7) & 1, (bArr[i5] >> 6) & 1, 0);
                return;
            }
        }
        byte b3 = bArr[i2 + 2];
        byte b4 = bArr[i2 + 3];
        this.f11519c = b3 & 255;
        int i6 = 0;
        while (true) {
            iArr = this.f11520d;
            if (i6 >= iArr.length) {
                break;
            }
            int i7 = this.f11519c;
            if (i7 == iArr[i6][0]) {
                if (i7 == 0) {
                    break;
                }
                this.f11518b = i6;
                break;
            }
            i6++;
        }
        int i8 = b4 & 255;
        if (i8 == 1) {
            if (i6 < iArr.length) {
                l0.b0.l0(iArr[i6][1], 0);
            }
        } else if (i8 == 0) {
            int i9 = this.f11518b;
            if (i9 < iArr.length && i9 != 255) {
                l0.b0.l0(iArr[i9][1], 1);
            }
            this.f11518b = 255;
        }
    }

    @Override // k0.nt
    public void W2() {
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 7) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }
}
