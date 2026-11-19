package k0;

import android.media.videoeditor.MediaArtistNativeHelper;
import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class kq extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7332c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f7333d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 18}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 13}, new int[]{19, 4}, new int[]{20, 3}, new int[]{22, 64}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7334e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f7335f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f7336g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f7337h = new c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f7338i = new d();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f7339j = new e();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(kq.this.f7336g);
            kq.this.f7334e = 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            kq kqVar = kq.this;
            int i2 = kqVar.f7334e - 1;
            kqVar.f7334e = i2;
            if (i2 > 0) {
                z.k.s(227, 129, 1, u0.b.f17301a0);
            } else {
                l0.b0.p0(kqVar.f7336g);
                kq.this.f7334e = 5;
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.s0();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.m();
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (o1.u.S("com.syu.fourcamera2") || u0.b.f17342o == 1 || SystemProperties.getInt("persist.lsec.fourcamera2.show", 0) != 0) {
                z.k.s(227, 144, 2, 38, 0);
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(this.f7335f, 1);
        st.y(this.f7339j);
        l0.b0.b(this.f7338i);
        w0.e.f17810a.a(this.f7338i, 1);
        w0.e.f17814e.a(this.f7338i, 1);
        u0.c.f17369a.a(this.f7338i, 1);
        y0.g.f18089d.a(this.f7337h, 1);
        y0.g.f18090e.a(this.f7337h, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8831h = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 != 32) {
            if (b2 != 36) {
                if (b2 == 38) {
                    st.i(bArr[i2 + 2], bArr[i2 + 3], false, MediaArtistNativeHelper.AudioSamplingFrequency.FREQ_12000);
                    return;
                } else {
                    if (b2 != 48) {
                        return;
                    }
                    st.M(new String(bArr, i2 + 2, i3 - 2));
                    return;
                }
            }
            byte b3 = bArr[i2 + 3];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b3 >> 1) & 1);
                st.z0(2, (b3 >> 0) & 1);
            } else {
                st.z0(1, (b3 >> 0) & 1);
                st.z0(2, (b3 >> 1) & 1);
            }
            st.z0(3, (b3 >> 2) & 1);
            st.z0(4, (b3 >> 3) & 1);
            st.z0(5, (b3 >> 4) & 1);
            return;
        }
        byte b4 = bArr[i2 + 2];
        byte b5 = bArr[i2 + 3];
        this.f7332c = b4 & 255;
        int i4 = 0;
        while (true) {
            iArr = this.f7333d;
            if (i4 >= iArr.length) {
                break;
            }
            int i5 = this.f7332c;
            if (i5 == iArr[i4][0]) {
                if (i5 == 0) {
                    break;
                }
                this.f7331b = i4;
                break;
            }
            i4++;
        }
        int i6 = b5 & 255;
        if (i6 == 1) {
            if (i4 < iArr.length) {
                l0.b0.l0(iArr[i4][1], 0);
            }
        } else if (i6 == 0) {
            int i7 = this.f7331b;
            if (i7 < iArr.length && i7 != 255) {
                l0.b0.l0(iArr[i7][1], 1);
            }
            this.f7331b = 255;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f7335f);
        l0.b0.p0(this.f7336g);
        st.p0(this.f7339j);
        l0.b0.p0(this.f7338i);
        w0.e.f17810a.d(this.f7338i);
        w0.e.f17814e.d(this.f7338i);
        u0.c.f17369a.d(this.f7338i);
        y0.g.f18089d.d(this.f7337h);
        y0.g.f18090e.d(this.f7337h);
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
