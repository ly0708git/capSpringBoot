const axios = require("axios");

module.exports = cds.service.impl(async function () {

  this.on("startBatch", async () => {

    console.log("Calling Spring Boot Batch...");

    await axios.post("http://localhost:8080/start-batch");

    return "Batch Started";

  });

});
