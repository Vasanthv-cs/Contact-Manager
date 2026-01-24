import axios from "axios";

const BASE_URL = "http://localhost:8080/api/contacts";

class ContactService {
  getAllContacts() {
    return axios.get(BASE_URL);
  }

  createContact(contact) {
    return axios.post(BASE_URL, contact);
  }

  getContactById(id) {
    return axios.get(`${BASE_URL}/${id}`);
  }

  updateContact(id, contact) {
    return axios.put(`${BASE_URL}/${id}`, contact);
  }

  deleteContact(id) {
    return axios.delete(`${BASE_URL}/${id}`);
  }
}

export default new ContactService();
