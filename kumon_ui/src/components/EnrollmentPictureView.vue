<template> 


    <div>
        <div class="row card-container">
            <div class="col enrollment-card" v-for="enrollment in enrollments" :key="enrollment.enrollmentId">
                <div class="enrollment-info">
                
                         <div class="enrollment-image">
                            <img :src="require('@/assets/a01.png')" alt="Enrollment image" class="enrollment-img" />
                        </div>

        		<div class="enrollment-name"><a :href="'#enrollment/' +  enrollment.enrollmentId"  target="_blank" class="enrollment-link">{{ enrollment.enrollmentDate }}</a></div>
		  	  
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
        enrollments: Array,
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

.enrollment-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.enrollment-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.enrollment-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.enrollment-info {
    margin-top: 0px;
}

.enrollment-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.enrollment-details p {
    margin-top: 0px;
    text-align: left;
}

.enrollment-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.enrollment-image {
	height: 200px;

}

.enrollment-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
