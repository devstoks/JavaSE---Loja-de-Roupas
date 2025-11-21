# 🏬 Sistema de Gerenciamento para Loja de Roupas — Java SE

![Java](https://img.shields.io/badge/Java-SE%2017-orange?style=for-the-badge&logo=java)
![Status](https://img.shields.io/badge/Status-Concluído-brightgreen?style=for-the-badge)
![License](https://img.shields.io/badge/License-Free-blue?style=for-the-badge)
![IDE](https://img.shields.io/badge/IDE-Eclipse-purple?style=for-the-badge&logo=eclipse)

Um sistema completo de gerenciamento para uma loja de roupas, desenvolvido em **Java SE**, aplicando **POO**, persistência em arquivos `.txt` e arquitetura organizada em camadas.  
Este projeto foi desenvolvido como projeto final do módulo do curso e simula um sistema real via console.

---

## 📦 Sobre o Projeto

> 🎯 **Objetivo:** Criar um sistema funcional para gerenciar clientes e produtos de uma loja de roupas, reforçando a base em POO e persistência de dados.

O sistema possui menus, validações, CRUD completo e leitura/escrita de arquivos.

---

## 🧰 Tecnologias Utilizadas

- ☕ **Java SE**  
- 🧱 **POO (Programação Orientada a Objetos)**  
- 📂 **Persistência com FileReader / FileWriter**  
- 🧵 **Tratamento de exceções**  
- 📚 **Coleções e manipulação de dados**  
- 🏛 **Arquitetura em camadas (frontend/backend/files)**  
- 🖥 **Console como interface**

---

## 🗂 Estrutura do Projeto


<img width="779" height="362" alt="image" src="https://github.com/user-attachments/assets/bfb82de6-1c66-4701-9ade-b8de829734db" />


---

## ⚙️ Funcionamento

### 🔹 Menu Principal
- `1` → Menu Cliente  
- `2` → Menu Produto  
- `s` → Sair  

---

### 🔹 Menu Cliente (CRUD)
- Cadastrar  
- Localizar  
- Editar  
- Excluir  
- Exibir total  
- Listar todos  

Clientes usam herança: `Pessoa` → `Cliente`.

---

### 🔹 Menu Produto
- Cadastrar  
- Localizar  
- Editar  
- Excluir  
- Listar  

---

## 💾 Persistência

O sistema utiliza arquivos `.txt`.  
Para edição/exclusão, usa a técnica do **arquivo temporário**:

1. Lê linha por linha  
2. Copia tudo para `temp.txt`  
3. Ignora/modifica a linha desejada  
4. Reescreve o arquivo original  

🔐 *Evita corrupção de dados sem usar banco de dados.*

---

## 🧠 Aprendizados

- POO aplicada em cenário real  
- Arquitetura por camadas  
- CRUDs completos  
- Manipulação segura de arquivos  
- Construção de menus funcionais  
- Validações e tratamento de erros  

---


## 🔗 Repositório

👉 **https://github.com/devstoks/JavaSE---Loja-de-Roupas**

---

## 📸 Screenshot

<img width="1913" height="841" alt="image" src="https://github.com/user-attachments/assets/1702224d-b8eb-4929-b324-bffb01b8b239" />

<img width="1918" height="966" alt="image" src="https://github.com/user-attachments/assets/c22a5ecd-3bce-4ce6-87f5-f14723725f04" />


---

### ✨ Desenvolvido por: **Matheus Camilo Borba**

