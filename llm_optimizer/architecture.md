Nếu chỉ xét **tối ưu ở cấp kiến trúc (architecture)**, tức là thay đổi chính mô hình thay vì kernel, quantization hay serving, thì có thể chia thành các hướng lớn sau.

---

# 1. Transformer cải tiến (Transformer Evolution)

Đây vẫn là dòng chủ đạo.

Các cải tiến phổ biến:

* **Grouped Query Attention (GQA)** → giảm KV cache.
* **Multi Query Attention (MQA)** → một K,V cho nhiều head.
* **Sliding Window Attention** → chỉ attention trong cửa sổ.
* **Dilated/Local Attention** → mở rộng receptive field.
* **Cross-layer Attention Sharing** → chia sẻ tham số giữa các layer.

Ví dụ:

* Llama 3
* Gemma
* Qwen
* DeepSeek

Mục tiêu:

* giảm FLOPs
* giảm memory
* giữ nguyên chất lượng

---

# 2. Sparse Transformer

Thay vì attention toàn bộ.

Ví dụ

```text
Dense

A A A A A A
│ │ │ │ │ │
xxxxxxxxxxxx

↓

Sparse

A A A A A A
│     │
│  │
│        │
```

Có các biến thể:

* Longformer
* BigBird
* Sparse Transformer
* Routing Transformer

Mục tiêu

context rất dài.

---

# 3. State Space Model (SSM)

Đây là hướng nổi nhất sau Transformer.

Ví dụ

* Mamba
* Mamba-2
* Falcon Mamba
* Hydra

Thay vì

```
Attention
```

chuyển thành

```
State Update
```

Ưu điểm

* O(n)

thay vì

* O(n²)

cho prefill.

---

# 4. Hybrid Attention + SSM

Hiện được xem là hướng rất hứa hẹn.

Ví dụ

```
Layer 1 Attention

↓

Layer 2 Mamba

↓

Layer 3 Mamba

↓

Layer 4 Attention
```

Model

* Jamba
* Zamba
* Nemotron Hybrid

Ý tưởng

Attention chỉ dùng khi thật sự cần.

---

# 5. Mixture of Experts (MoE)

Không thay đổi Attention.

Thay đổi FFN.

```
Token

↓

Router

↓

Expert 7

Expert 42

Expert 81
```

Thay vì

```
4096 neurons
```

chỉ chạy

```
512 neurons
```

Mục tiêu

* tăng parameter
* không tăng FLOPs tương ứng

Ví dụ

* Mixtral
* DeepSeek
* Gemma MoE
* Qwen MoE

---

# 6. Mixture of Depths (MoD)

Khác MoE.

Không chọn Expert.

Mà chọn Layer.

```
Token A

↓

Layer1

↓

Layer2

↓

Layer5

↓

Output
```

Token khác

```
Layer1

↓

Layer2

↓

Layer3

↓

...

↓

Layer32
```

Token dễ

↓

ít layer.

Token khó

↓

nhiều layer.

---

# 7. Dynamic Computation

Bao gồm

### Early Exit

```
Layer 20

↓

đủ tự tin

↓

STOP
```

Không chạy hết.

---

### Layer Skip

Một số layer bị bỏ qua.

Ví dụ

```
1

2

3

(skip)

5

(skip)

7
```

---

### Adaptive Computation

Model quyết định

"token này khó"

↓

chạy thêm.

---

# 8. Linear Attention

Ý tưởng

thay Softmax Attention bằng kernel.

Ví dụ

* Performer
* Linear Transformer
* FAVOR+
* DeltaNet
* Kimi Linear

Độ phức tạp

```
O(n)
```

thay vì

```
O(n²)
```

---

# 9. Memory-Augmented Architecture

Thêm memory ngoài Transformer.

Ví dụ

```
Transformer

↓

Memory Bank

↓

Transformer
```

Có

* RETRO
* Memorizing Transformer

---

# 10. Retrieval-native Architecture

Khác RAG.

Retriever trở thành một phần của model.

Ví dụ

```
Question

↓

Retriever

↓

Transformer

↓

Answer
```

---

# 11. Recurrent Transformer

Kết hợp

Transformer

*

RNN.

Ví dụ

* Transformer-XL
* RWKV
* RetNet

---

# 12. Latent-space Architecture

Không decode trực tiếp từng token.

Ví dụ

```
Token

↓

Latent

↓

Processing

↓

Token
```

Đây là hướng đang được nghiên cứu nhiều để giảm chi phí xử lý.

---

# 13. Diffusion Language Model

Thay vì

```
Next Token
```

thành

```
Denoising
```

Ví dụ

* LLaDA
* Dream
* DFlash (chỉ áp dụng diffusion cho drafter trong speculative decoding, không phải thay toàn bộ LLM)

Đây vẫn là hướng nghiên cứu, chưa thay thế autoregressive trong các mô hình nền tảng.

---

# 14. Multi-Token Architecture

Không chỉ huấn luyện dự đoán

```
t+1
```

mà

```
t+1
t+2
t+3
...
```

Ví dụ

* Multi-Token Prediction (MTP)
* Medusa heads

Mục tiêu

giảm bottleneck khi decoding.

---

# Xu hướng kiến trúc đáng chú ý nhất (2025–2026)

Nếu phải xếp theo mức độ ảnh hưởng và tiềm năng, tôi sẽ chia thành ba nhóm:

### Đã chứng minh hiệu quả và đang được dùng

* **MoE (Mixture of Experts)** – tăng quy mô mô hình mà không tăng FLOPs tương ứng.
* **Transformer cải tiến** (GQA, MQA, Sliding Window...) – gần như đã trở thành tiêu chuẩn.
* **Hybrid Transformer–SSM** – kết hợp ưu điểm của attention và state-space.

### Rất tiềm năng nhưng đang trong giai đoạn phát triển

* **Mamba-2 và các SSM thế hệ mới**.
* **Mixture of Depths** và các kiến trúc dynamic computation.
* **Linear Attention thế hệ mới** (ví dụ Kimi Linear).

### Hướng nghiên cứu dài hạn

* **Diffusion Language Models**.
* **Latent-space Language Models**.
* **Retrieval-native architectures**.
* **Memory-augmented architectures**.

Theo nhiều nhà nghiên cứu, **Transformer sẽ chưa biến mất trong vài năm tới**. Thay vào đó, xu hướng có khả năng cao là các mô hình **lai (hybrid)**: attention được giữ ở những phần cần khả năng tương tác toàn cục, còn SSM, MoE và dynamic computation được dùng để giảm chi phí tính toán và mở rộng khả năng xử lý ngữ cảnh dài.
