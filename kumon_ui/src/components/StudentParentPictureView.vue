<template> 


    <div>
        <div class="row card-container">
            <div class="col studentParent-card" v-for="studentParent in studentParents" :key="studentParent.studentParentId">
                <div class="studentParent-info">
                
                         <div class="studentParent-image">
                            <img :src="require('@/assets/a01.png')" alt="StudentParent image" class="studentParent-img" />
                        </div>

  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        studentParents: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.studentParent-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.studentParent-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.studentParent-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.studentParent-info {
    margin-top: 0px;
}

.studentParent-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.studentParent-details p {
    margin-top: 0px;
    text-align: left;
}

.studentParent-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.studentParent-image {
	height: 200px;

}

.studentParent-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
