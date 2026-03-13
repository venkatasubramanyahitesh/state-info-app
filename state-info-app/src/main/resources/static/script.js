window.onload = function () {

    fetch("/states")
        .then(res => res.json())
        .then(data => {

            const dropdown = document.getElementById("stateDropdown");

            data.forEach(state => {
                const option = document.createElement("option");
                option.value = state.id;
                option.textContent = state.stateName;
                dropdown.appendChild(option);
            });
        });
};

document.getElementById("stateDropdown").addEventListener("change", function () {

    const stateId = this.value;

    document.getElementById("stateCard").classList.remove("d-none");
    document.getElementById("loader").classList.remove("d-none");

    fetch(`/states/${stateId}`)
        .then(res => res.json())
        .then(data => {

            document.getElementById("loader").classList.add("d-none");

            document.getElementById("stateName").innerText = data.state.stateName;
            document.getElementById("capital").innerText = data.capital;
            document.getElementById("population").innerText = data.population.toLocaleString();
            document.getElementById("area").innerText = data.area;
            document.getElementById("summary").innerText = data.summary;
        });
});