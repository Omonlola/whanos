# Whanos Infrastructure

This repository defines the automated deployment system (Whanos) that uses:
- Docker
- Jenkins
- Kubernetes
- Ansible

Run the following to deploy:
```bash
ansible-playbook -i ansible/inventory/hosts.ini ansible/deploy_whanos.yml
