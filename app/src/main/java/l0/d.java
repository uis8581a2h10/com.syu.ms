package l0;

import k0.pt;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class d extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f13074c = new byte[1024];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13075d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13076e = 0;

    @Override // l0.a
    public void b(byte[] bArr) {
        super.b(bArr);
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        System.arraycopy(bArr, 0, this.f13074c, this.f13075d, bArr.length);
        int length = this.f13075d + bArr.length;
        this.f13075d = length;
        if (length >= 11) {
            while (true) {
                int i2 = this.f13076e;
                if (i2 >= length) {
                    break;
                }
                if (i2 + 10 <= this.f13075d) {
                    byte[] bArr2 = this.f13074c;
                    if (bArr2[i2] == 85 && bArr2[i2 + 10] == -86) {
                        pt.f9197d.U2(bArr2, i2, 11);
                    } else {
                        this.f13076e = i2 + 1;
                    }
                }
                this.f13076e++;
            }
        } else {
            this.f13076e = 0;
        }
        int i3 = this.f13076e;
        if (i3 != 0) {
            int i4 = this.f13075d - i3;
            this.f13075d = i4;
            if (i4 > 0) {
                byte[] bArr3 = this.f13074c;
                System.arraycopy(bArr3, i3, bArr3, 0, i4);
            }
            this.f13076e = 0;
        }
    }

    @Override // l0.a
    public void f(int... iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        iArr2[0] = 233;
        for (int i2 = 1; i2 < length; i2++) {
            iArr2[i2] = iArr[i2];
        }
        a.d(iArr2);
        a.f.p().t(LogType.CANBUS, "Write---->: " + o1.b0.e(iArr2, 1, length - 1));
    }
}
