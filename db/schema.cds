namespace demo; // 确保这里是 demo

entity Orders {
    key ID    : UUID;
    customer  : String;
    amount    : Decimal(10,2);
}

// 如果你还要用之前的 Books_texts，可以写在一起
entity Books_texts {
    key ID     : Integer;
    key locale : String(14);
    title      : String;
    descr      : String;
}