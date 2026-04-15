Phần 1 :
1. Input / Output

Input: withdrawAmount (Long)

Output: Hợp lệ nếu:
≥ 50.000
chia hết cho 10.000

Không hợp lệ nếu:
null
< 50.000
không chia hết cho 10.000
số âm

2. Giải pháp
Sử dụng Custom Annotation: @MultipleOfTenThousand

Gắn annotation này vào DTO (WithdrawRequestDto)

Logic validate được xử lý trong ConstraintValidator

->Tách biệt logic khỏi Controller (đúng Clean Code + JSR 380)


3. Pseudocode (Validator)
function isValid(value):

    if value == null:
        return false

    if value < 50000:
        return false

    if value % 10000 != 0:
        return false

    return true