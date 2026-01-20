#!/bin/bash

# Must be run as root
if [ "$EUID" -ne 0 ]; then
  echo "Please run this script with sudo"
  exit 1
fi

# ===== GROUP CREATION =====
while true; do
  read -p "Enter new group name: " groupname

  if [ -z "$groupname" ]; then
    echo "Group name cannot be empty."
    continue
  fi

  if getent group "$groupname" > /dev/null; then
    echo "Group already exists. Try another."
  else
    groupadd "$groupname"
    echo "Group '$groupname' created."
    break
  fi
done

# ===== USER CREATION =====
while true; do
  read -p "Enter new username: " username

  if [ -z "$username" ]; then
    echo "Username cannot be empty."
    continue
  fi

  if getent passwd "$username" > /dev/null; then
    echo "User already exists. Try another."
  else
    useradd -m -s /bin/bash -g "$groupname" "$username"
    echo "User '$username' created."
    break
  fi
done

# ===== SET PASSWORD =====
passwd "$username"

# ===== CREATE DIRECTORY =====
userdir="/$username"
mkdir "$userdir"

# ===== OWNERSHIP & PERMISSIONS =====
chown "$username:$groupname" "$userdir"
chmod 770 "$userdir"
chmod +t "$userdir"

echo "================================="
echo "User management completed"
echo "Directory created: $userdir"
echo "================================="
