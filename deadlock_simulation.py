import threading
import time

# --- Shared resources (bank accounts) ---
class Account:
    def __init__(self, name, balance):
        self.name = name
        self.balance = balance
        self.lock = threading.Semaphore(1)

# Create two accounts
account1 = Account("Account 1", 1000)
account2 = Account("Account 2", 1000)

# -------------------------------------------
# Transfer function that WILL CAUSE DEADLOCK
# -------------------------------------------
def transfer(from_acc, to_acc, amount):
    print(f"{threading.current_thread().name} trying to lock {from_acc.name}")
    from_acc.lock.acquire()
    print(f"{threading.current_thread().name} locked {from_acc.name}")

    time.sleep(0.5)  # delay to force deadlock

    print(f"{threading.current_thread().name} trying to lock {to_acc.name}")
    to_acc.lock.acquire()  # <-- DEADLOCK happens here
    print(f"{threading.current_thread().name} locked {to_acc.name}")

    # Critical section
    from_acc.balance -= amount
    to_acc.balance += amount

    print(f"{threading.current_thread().name} transferred {amount}$")

    # Unlock
    to_acc.lock.release()
    from_acc.lock.release()


# ------------------------
# Thread functions
# ------------------------
def thread1():
    transfer(account1, account2, 100)

def thread2():
    transfer(account2, account1, 200)


# ------------------------
# Run 2 threads
# ------------------------
t1 = threading.Thread(target=thread1, name="Thread-1")
t2 = threading.Thread(target=thread2, name="Thread-2")

t1.start()
t2.start()

t1.join()
t2.join()
