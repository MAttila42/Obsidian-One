# 9. óra feladatok

## UNDO

### 1. Feladat

```plaintext
<ABORT U>
WRITE(A, 10)
OUTPUT(A)
<ABORT T>
FLUSH LOG
```

### 2. Feladat

```plaintext
WRITE(D, 40)
OUTPUT(D)
WRITE(C, 30)
OUTPUT(C)
WRITE(B, 20)
OUTPUT(B)
<ABORT U>
WRITE(A, 10)
OUTPUT(A)
<ABORT T>
FLUSH LOG
```

### 3. Feladat

```plaintext
WRITE(A, 11)
OUTPUT(A)
WRITE(C, 30)
OUTPUT(C)
WRITE(A, 10)
OUTPUT(A)
<ABORT T>
FLUSH LOG
```

### 4. Feladat

```plaintext
WRITE(E, 50)
OUTPUT(E)
WRITE(A, 11)
OUTPUT(A)
WRITE(C, 30)
OUTPUT(C)
WRITE(A, 10)
OUTPUT(A)
<ABORT T>
FLUSH LOG
```

### 5. Feladat

```plaintext
```

(semmit sem kell csinálni)

## REDO

### 1

```plaintext
```

(semmit sem kell csinálni)

### 2

```plaintext
WRITE(B, 20)
OUTPUT(B)
WRITE(D, 40)
OUTPUT(D)
WRITE(B, 21)
OUTPUT(B)
<END U>
FLUSH LOG
```

### 3

```plaintext
WRITE(B, 20)
OUTPUT(B)
WRITE(D, 40)
OUTPUT(D)
WRITE(B, 21)
OUTPUT(B)
<END U>
FLUSH LOG
```

### 4

```plaintext
WRITE(A, 10)
OUTPUT(A)
WRITE(B, 20)
OUTPUT(B)
WRITE(C, 30)
OUTPUT(C)
WRITE(D, 40)
OUTPUT(D)
WRITE(A, 11)
OUTPUT(A)
WRITE(B, 21)
OUTPUT(B)
<END U>
WRITE(E, 50)
OUTPUT(E)
<END T>
FLUSH LOG
```

### 5

```plaintext
WRITE(A, 10)
OUTPUT(A)
WRITE(C, 30)
OUTPUT(C)
WRITE(A, 11)
OUTPUT(A)
WRITE(E, 50)
OUTPUT(E)
<END T>
FLUSH LOG
```

## UNDO/REDO

### 1.f

```plaintext
<ABORT U>
WRITE(A, 10)
OUTPUT(A)
<ABORT T>
FLUSH LOG
```

### 2.f

```plaintext
WRITE(B, 21)
OUTPUT(B)
WRITE(D, 41)
OUTPUT(D)
<END U>
WRITE(C, 30)
OUTPUT(C)
WRITE(A, 10)
OUTPUT(A)
<ABORT T>
FLUSH LOG
```

### 3.f

```plaintext
WRITE(B, 21)
OUTPUT(B)
WRITE(D, 41)
OUTPUT(D)
<END U>
WRITE(E, 50)
OUTPUT(E)
WRITE(C, 30)
OUTPUT(C)
WRITE(A, 10)
OUTPUT(A)
<ABORT T>
FLUSH LOG
```

### 4.f

```plaintext
WRITE(A, 11)
OUTPUT(A)
WRITE(B, 21)
OUTPUT(B)
WRITE(C, 31)
OUTPUT(C)
WRITE(D, 41)
OUTPUT(D)
<END U>
WRITE(E, 51)
OUTPUT(E)
<END T>
FLUSH LOG
```

### 5.f

```plaintext
WRITE(A, 11)
OUTPUT(A)
WRITE(C, 31)
OUTPUT(C)
WRITE(E, 51)
OUTPUT(E)
<END T>
FLUSH LOG
```
