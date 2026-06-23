import http from "k6/http";
import { sleep, check } from "k6";
// Define 10 users running simultaneously for a quick burst
export const options = {
  vus: 10,
  duration: "2s",
};

export default function () {
  const url = "http://localhost:8080/api/v1/auth/sign-in";
  const payload = JSON.stringify({
    user_email: "test@gmail.com",
    user_password: "Wrong@1234",
  });

  const params = {
    headers: {
      "Content-Type": "application/json",
    },
  };

  // This fires requests rapidly across all 10 virtual users
  const res = http.post(url, payload, params);

  check(res, {
    "status is 429 (Rate Limited)": (r) => r.status === 429,
    "status is 409 (Duplicate blocked)": (r) => r.status === 409,
    "status is 200 (Success)": (r) => r.status === 200,
    "status is 401 (Unauthorized)": (r) => r.status == 401,
  });
}
