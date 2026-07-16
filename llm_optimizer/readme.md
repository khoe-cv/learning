| Nhóm                 | Công nghệ tiêu biểu                                      | Giải quyết              |
| -------------------- | -------------------------------------------------------- | ----------------------- |
| **Kiến trúc**        | Mamba-2, SSM, hybrid SSM-Attention                       | Attention/context cost  |
| **Sinh nhiều token** | MTP, speculative decoding, EAGLE, DFlash/block diffusion | Decode tuần tự          |
| **Quantization**     | AWQ, GPTQ, GGUF, FP4/NVFP4                               | Weight memory/bandwidth |
| **KV compression**   | TurboQuant, FP8 KV, KIVI                                 | KV-cache                |
| **Attention kernel** | FlashAttention, PagedAttention                           | Memory I/O              |
| **Serving**          | vLLM, SGLang, TensorRT-LLM                               | Batching/scheduling     |
| **MoE**              | Sparse MoE, expert parallelism                           | Compute/parameter       |
| **Cache**            | Prefix cache, prompt cache, KV reuse                     | Prefill lặp lại         |
