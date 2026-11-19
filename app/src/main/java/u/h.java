package u;

import java.io.PrintWriter;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
public class h extends PrintWriter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public StringBuilder f17249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public char[] f17250d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17251e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f17252f;

    public h(Writer writer, String str) {
        this(writer, str, -1);
    }

    public void a() {
        this.f17249c.delete(0, this.f17247a.length());
        this.f17250d = null;
    }

    public void b() {
        this.f17249c.append(this.f17247a);
        this.f17250d = null;
    }

    public final void c() {
        if (this.f17252f) {
            this.f17252f = false;
            if (this.f17249c.length() != 0) {
                if (this.f17250d == null) {
                    this.f17250d = this.f17249c.toString().toCharArray();
                }
                char[] cArr = this.f17250d;
                super.write(cArr, 0, cArr.length);
            }
        }
    }

    public void d(String str, Object obj) {
        print(str + "=" + String.valueOf(obj) + " ");
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(char[] cArr, int i2, int i3) {
        int length = this.f17249c.length();
        int i4 = i3 + i2;
        int i5 = i2;
        while (i2 < i4) {
            int i6 = i2 + 1;
            char c2 = cArr[i2];
            this.f17251e++;
            if (c2 == '\n') {
                c();
                super.write(cArr, i5, i6 - i5);
                this.f17252f = true;
                this.f17251e = 0;
                i5 = i6;
            }
            int i7 = this.f17248b;
            if (i7 > 0 && this.f17251e >= i7 - length) {
                if (this.f17252f) {
                    c();
                    super.write(cArr, i5, i6 - i5);
                    super.write(10);
                    this.f17252f = true;
                    this.f17251e = 0;
                    i5 = i6;
                } else {
                    super.write(10);
                    this.f17252f = true;
                    this.f17251e = i6 - i5;
                }
            }
            i2 = i6;
        }
        if (i5 != i2) {
            c();
            super.write(cArr, i5, i2 - i5);
        }
    }

    public h(Writer writer, String str, int i2) {
        super(writer);
        this.f17249c = new StringBuilder();
        this.f17252f = true;
        this.f17247a = str;
        this.f17248b = i2;
    }
}
