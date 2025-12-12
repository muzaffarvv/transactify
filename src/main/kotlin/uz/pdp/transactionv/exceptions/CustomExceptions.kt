package uz.pdp.transactionv.exceptions

class ResourceNotFoundException(msg: String) : RuntimeException(msg)

class BadRequestException(msg: String) : RuntimeException(msg)

class DuplicateResourceException(msg: String) : RuntimeException(msg)

class InsufficientBalanceException(msg: String) : RuntimeException(msg)

class InsufficientStockException(msg: String) : RuntimeException(msg)
