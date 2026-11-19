package z0;

import android.util.Log;
import java.util.Arrays;
import o1.b0;
import o1.n;
import o1.s0;
import y0.f;

/* JADX INFO: loaded from: classes2.dex */
public class c extends a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f18279i = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f18280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f18281f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f18282g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f18283h;

    public c(n nVar, int i2) {
        super(nVar, i2);
        this.f18280e = 64;
        this.f18281f = 0;
        this.f18282g = new int[]{0, 15, 1, 208, 2, 0, 3, 200, 4, 0, 5, 0, 6, 0, 7, 1, 255, 255};
        this.f18283h = 8;
        if (h(0, 15) > 0) {
            f18279i = 2;
        }
    }

    @Override // z0.a
    public boolean a(int i2, y.b bVar) {
        if (i2 != 87) {
            return false;
        }
        int i3 = this.f18271d;
        if (i3 >= 0) {
            int[] iArr = new int[1];
            iArr[0] = i3 > 64 ? 1 : 2;
            e(bVar, i2, iArr);
        }
        return true;
    }

    @Override // z0.a
    public void b() {
        int i2;
        int iH;
        if (f18279i < 0) {
            return;
        }
        int[] iArr = new int[15];
        int i3 = 0;
        for (int i4 = 0; i4 < 15; i4++) {
            int iG = g(23);
            if (iG > 64) {
                i3++;
            }
            iArr[i4] = iG;
            s0.C(1L);
        }
        Log.e("amp", "digitalAmp Reg17: " + Arrays.toString(iArr));
        int length = this.f18282g.length / 2;
        int i5 = -56;
        if (this.f18281f == 2) {
            i2 = -56;
        } else {
            i2 = 64;
            i5 = 64;
        }
        if (i3 >= 15) {
            this.f18271d = 74;
        } else {
            this.f18271d = 0;
        }
        Log.e("amp", " ampType : " + this.f18271d);
        if (this.f18271d <= 64) {
            h(0, 15);
            h(1, 16);
            h(2, i5);
            iH = h(3, 1);
        } else {
            int length2 = this.f18282g.length / 2;
            int iH2 = 0;
            for (int i6 = 0; i6 < length2; i6++) {
                int[] iArr2 = this.f18282g;
                int i7 = i6 * 2;
                int i8 = iArr2[i7];
                int i9 = iArr2[i7 + 1];
                if (i8 != 255 || i9 != 255) {
                    int[] iArr3 = new int[1];
                    if (i8 == 3) {
                        i9 = i2;
                    }
                    iArr3[0] = i9;
                    iH2 = h(i8, iArr3);
                    if (iH2 < 0) {
                        break;
                    }
                }
            }
            iH = iH2;
        }
        if (iH < 0) {
            this.f18271d = -1;
        }
        Log.e("amp", "ampType : " + this.f18271d);
    }

    @Override // z0.a
    public void c(boolean z2) {
        int i2 = this.f18271d;
        if (i2 < 0) {
            return;
        }
        int i3 = this.f18281f == 2 ? -56 : 64;
        if (i2 <= 64) {
            if (z2) {
                h(2, i3);
            } else {
                h(2, i3 | 6);
            }
        } else if (z2) {
            h(2, 0);
        } else {
            h(2, 24);
        }
        Log.e("amp", "digitalAmp ampType : " + this.f18271d + " dspType: " + this.f18281f + " hasAmp: " + f18279i + " mute: " + z2);
    }

    @Override // z0.a
    public void d() {
        if (f18279i < 0) {
            return;
        }
        int i2 = f.f18026a;
        if (i2 == 16 || i2 == 21) {
            this.f18281f = 2;
        } else {
            this.f18281f = 0;
        }
        h(3, 200);
        h(4, 0);
        h(7, 0);
    }

    public synchronized int g(int i2) {
        return this.f18269b.g(108, i2);
    }

    public synchronized int h(int i2, int... iArr) {
        int iD;
        iD = -1;
        int i3 = 0;
        while (i3 < 8) {
            iD = this.f18269b.d(108, new int[]{i2}, iArr);
            if (iD > 0) {
                break;
            }
            i3++;
        }
        Log.e("amp", ">>>>>>>>>>  write " + String.format("%02X  ", Integer.valueOf(i2)) + b0.e(iArr, 0, iArr.length) + " result : " + iD + " reWr:" + i3);
        return iD;
    }
}
