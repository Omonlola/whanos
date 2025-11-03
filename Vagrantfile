Vagrant.configure("2") do |config|
  config.ssh.insert_key = false  # garde la clé par défaut de Vagrant (facilite Ansible)

  # --- MASTER ---
  config.vm.define "master" do |master|
    master.vm.box = "ubuntu/jammy64"
    master.vm.hostname = "whanos-master"
    master.vm.network "private_network", ip: "192.168.56.10"

    master.vm.provider "virtualbox" do |vb|
      vb.memory = "4096"
      vb.cpus = 2
      vb.name = "whanos-master"
    end

    # 👉 C’est ici qu’on lance Ansible (depuis le master)
    master.vm.provision "ansible" do |ansible|
      ansible.playbook = "ansible/playbooks/deploy-infrastructure.yml"
      ansible.inventory_path = "ansible/inventory/hosts.ini"
      ansible.config_file = "ansible/ansible.cfg"
      ansible.limit = "all"
      ansible.verbose = "v"
    end
  end

  # --- WORKERS ---
  (1..2).each do |i|
    config.vm.define "worker#{i}" do |worker|
      worker.vm.box = "ubuntu/jammy64"
      worker.vm.hostname = "whanos-worker#{i}"
      worker.vm.network "private_network", ip: "192.168.56.#{10 + i}"

      worker.vm.provider "virtualbox" do |vb|
        vb.memory = "2048"
        vb.cpus = 2
        vb.name = "whanos-worker#{i}"
      end
    end
  end
end
